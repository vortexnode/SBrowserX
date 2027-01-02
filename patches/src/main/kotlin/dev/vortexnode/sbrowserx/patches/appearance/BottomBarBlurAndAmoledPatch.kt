package dev.vortexnode.sbrowserx.patches.appearance

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.bytecodePatch
import com.android.tools.smali.dexlib2.AccessFlags
import com.android.tools.smali.dexlib2.Opcode
import com.android.tools.smali.dexlib2.iface.instruction.OneRegisterInstruction
import com.android.tools.smali.dexlib2.iface.instruction.ReferenceInstruction
import com.android.tools.smali.dexlib2.iface.reference.MethodReference
import dev.vortexnode.sbrowserx.patches.core.sbrowserXCorePatch
import dev.vortexnode.sbrowserx.shared.Constants.COMPATIBILITY_SBROWSER
import dev.vortexnode.sbrowserx.shared.findMethodOrThrow

private const val DEVICE_FEATURE_UTILS_CLASS =
    "Lcom/sec/android/app/sbrowser/common/device/DeviceFeatureUtils;"
private const val BOTTOMBAR_CLASS =
    "Lcom/sec/android/app/sbrowser/toolbar/Bottombar;"
private const val TOOLBAR_CLASS =
    "Lcom/sec/android/app/sbrowser/toolbar/Toolbar;"
private const val TOOLBAR_LAYOUT_CLASS =
    "Lcom/sec/android/app/sbrowser/toolbar/ToolbarLayout;"
private const val TOOLBAR_BG_DRAWABLE_CLASS =
    "Lcom/sec/android/app/sbrowser/toolbar/ToolbarBackgroundDrawable;"
private const val MORE_MENU_HANDLER_CLASS =
    "Lcom/sec/android/app/sbrowser/toolbar/MoreMenuHandler;"
private const val MORE_MENU_ADAPTER_CLASS =
    "Lcom/sec/android/app/sbrowser/toolbar/MoreMenuRecyclerAdapter;"
private const val GRADIENT_DRAWABLE_FACTORY_CLASS =
    "Lcom/sec/android/app/sbrowser/toolbar/blur/GradientDrawableFactory;"
private const val GRADIENT_BITMAP_FACTORY_CLASS =
    "Lcom/sec/android/app/sbrowser/hide_toolbar/GradientBitmapFactory;"
private const val HIDE_TOOLBAR_HANDLER_FOCUS_ONEUI9_CLASS =
    "Lcom/sec/android/app/sbrowser/hide_toolbar/HideToolbarHandlerFocusOneUi9;"
private const val HIDE_TOOLBAR_HANDLER_FOCUS_CLASS =
    "Lcom/sec/android/app/sbrowser/hide_toolbar/HideToolbarHandlerFocus;"
private const val HIDE_TOOLBAR_HANDLER_COMPACT_CLASS =
    "Lcom/sec/android/app/sbrowser/hide_toolbar/HideToolbarHandlerCompact;"
private const val TIN_CONTENT_VIEW_CORE_CLASS =
    "Lcom/sec/terrace/content/browser/TinContentViewCore;"

@Suppress("unused")
val bottomBarBlurAndAmoledPatch = bytecodePatch(
    name = "AMOLED Black & Bottom Bar Transparency",
    description = "Adds adjustable toolbar and bottom bar transparency with frosted-glass blur and pure AMOLED black mode for the browser interface.",
    default = true,
) {
    compatibleWith(COMPATIBILITY_SBROWSER)
    dependsOn(sbrowserXCorePatch)

    execute {
        // 1. DeviceFeatureUtils.isToolbarBlurSupported()Z (.locals 0)
        // Forces real-time blur pipeline ON when user enables it, or OFF when disabled.
        val blurMethod = findMethodOrThrow(
            classType = DEVICE_FEATURE_UTILS_CLASS,
            methodName = "isToolbarBlurSupported",
            parameterTypes = emptyList(),
            returnType = "Z",
        )
        val blurInsns = blurMethod.implementation?.instructions
            ?: error("Missing instructions in isToolbarBlurSupported")
        blurMethod.addInstructions(
            blurInsns.size - 1,
            """
                invoke-static {p0}, Ldev/vortexnode/sbrowserx/extension/SBrowserXHooks;->isToolbarBlurAllowed(Z)Z
                move-result p0
            """.trimIndent(),
        )

        // 1b. BottombarColor.getIconColor(ThemeParam)I (.registers 4 -> v0/v1 free)
        // Routes ALL monochrome bottom bar icons (tabs, home, +, X, more, settings, notifications, assist)
        // through Material You when enabled, leaving stock colors and Golden Blur 100% untouched when disabled.
        val bbIconColorMethod = findMethodOrThrow(
            classType = "Lcom/sec/android/app/sbrowser/toolbar/BottombarColor;",
            methodName = "getIconColor",
            parameterTypes = listOf("Lcom/sec/android/app/sbrowser/common/toolbar/ThemeParam;"),
            returnType = "I",
        )
        bbIconColorMethod.addInstructions(
            0,
            """
                invoke-virtual {p1}, Lcom/sec/android/app/sbrowser/common/toolbar/ThemeParam;->isMaliciousSite()Z
                move-result v0
                if-nez v0, :sbrowserx_stock_bb_icon
                iget-object v0, p0, Lcom/sec/android/app/sbrowser/toolbar/BottombarColor;->mContext:Landroid/content/Context;
                invoke-static {v0}, Ldev/vortexnode/sbrowserx/extension/SBrowserXHooks;->getBottomBarIconColorOverride(Landroid/content/Context;)I
                move-result v0
                if-eqz v0, :sbrowserx_stock_bb_icon
                return v0
                :sbrowserx_stock_bb_icon
                nop
            """.trimIndent(),
        )

        // 2. Bottombar.getBackgroundColor(ThemeParam)I (.locals 1)
        // Uses AMOLED pure black in night mode when enabled, and preserves translucent alpha.
        val bgMethod = findMethodOrThrow(
            classType = BOTTOMBAR_CLASS,
            methodName = "getBackgroundColor",
            parameterTypes = listOf("Lcom/sec/android/app/sbrowser/common/toolbar/ThemeParam;"),
            returnType = "I",
        )
        bgMethod.addInstructions(
            0,
            """
                invoke-virtual {p1}, Lcom/sec/android/app/sbrowser/common/toolbar/ThemeParam;->isNightMode()Z
                move-result v0
                if-eqz v0, :sbrowserx_stock_bg
                invoke-static {}, Ldev/vortexnode/sbrowserx/extension/SBrowserXHooks;->isAmoledBlackEnabled()Z
                move-result v0
                if-eqz v0, :sbrowserx_stock_bg
                invoke-static {}, Ldev/vortexnode/sbrowserx/extension/SBrowserXHooks;->getAmoledBottomBarColor()I
                move-result v0
                return v0
                :sbrowserx_stock_bg
                nop
            """.trimIndent(),
        )

        // 3. Toolbar.isTranslucentColor(I)Z (.locals 0, p0 unused as 'this' in stock body)
        // Ensures Toolbar always routes through setGradientBackground when blur is ON,
        // even when a website provides an opaque theme-color.
        val translucentMethod = findMethodOrThrow(
            classType = TOOLBAR_CLASS,
            methodName = "isTranslucentColor",
            parameterTypes = listOf("I"),
            returnType = "Z",
        )
        translucentMethod.addInstructions(
            0,
            """
                if-eqz p1, :sbrowserx_stock_translucent
                invoke-static {}, Ldev/vortexnode/sbrowserx/extension/SBrowserXHooks;->isBottomBarBlurEnabled()Z
                move-result p0
                if-eqz p0, :sbrowserx_stock_translucent
                const/4 p0, 0x1
                return p0
                :sbrowserx_stock_translucent
                nop
            """.trimIndent(),
        )

        // 4. GradientDrawableFactory.createToolbarGradientDrawable(Context, I)GradientDrawable (.locals 1)
        // Replaces Samsung's nearly-opaque 0xFF->0xFA gradient with true frosted-glass alpha gradient.
        val toolbarGradMethod = findMethodOrThrow(
            classType = GRADIENT_DRAWABLE_FACTORY_CLASS,
            methodName = "createToolbarGradientDrawable",
            parameterTypes = listOf("Landroid/content/Context;", "I"),
            returnType = "Landroid/graphics/drawable/GradientDrawable;",
        )
        toolbarGradMethod.addInstructions(
            0,
            """
                invoke-static {p0, p1}, Ldev/vortexnode/sbrowserx/extension/SBrowserXHooks;->createToolbarGlassDrawable(Landroid/content/Context;I)Landroid/graphics/drawable/GradientDrawable;
                move-result-object v0
                if-eqz v0, :sbrowserx_stock_tb_grad
                return-object v0
                :sbrowserx_stock_tb_grad
                nop
            """.trimIndent(),
        )

        // 5. GradientDrawableFactory.createBottombarGradientDrawable(Context, I)GradientDrawable (.locals 0)
        // Zero new locals: returns glass GradientDrawable when enabled, or stock-equivalent fallback.
        val bottombarGradMethod = findMethodOrThrow(
            classType = GRADIENT_DRAWABLE_FACTORY_CLASS,
            methodName = "createBottombarGradientDrawable",
            parameterTypes = listOf("Landroid/content/Context;", "I"),
            returnType = "Landroid/graphics/drawable/GradientDrawable;",
        )
        bottombarGradMethod.addInstructions(
            0,
            """
                invoke-static {p0, p1}, Ldev/vortexnode/sbrowserx/extension/SBrowserXHooks;->createBottombarGlassDrawable(Landroid/content/Context;I)Landroid/graphics/drawable/GradientDrawable;
                move-result-object p0
                return-object p0
            """.trimIndent(),
        )

        // 6. GradientBitmapFactory.createGradientBitmap(IIIZ)Bitmap (.locals 10)
        // Matches scroll-compositor bitmap gradient alpha to the resting glass alpha (no white flash on scroll).
        val gradBmpMethod = findMethodOrThrow(
            classType = GRADIENT_BITMAP_FACTORY_CLASS,
            methodName = "createGradientBitmap",
            parameterTypes = listOf("I", "I", "I", "Z"),
            returnType = "Landroid/graphics/Bitmap;",
        )
        gradBmpMethod.addInstructions(
            0,
            """
                invoke-static {p0, p1, p2, p3}, Ldev/vortexnode/sbrowserx/extension/SBrowserXHooks;->createGlassGradientBitmapOrNull(IIIZ)Landroid/graphics/Bitmap;
                move-result-object v0
                if-eqz v0, :sbrowserx_stock_grad_bmp
                return-object v0
                :sbrowserx_stock_grad_bmp
                nop
            """.trimIndent(),
        )

        // 7. TinContentViewCore.enableBlurEffectOnToolbar(BitmapLayer, IIIIIFI)V (.locals 13)
        // Boosts Chromium compositor GPU blur radius (30 -> 48..68) and lowers tint alpha
        // so it doesn't double-stack with the Android View overlay.
        val nativeBlurMethod = findMethodOrThrow(
            classType = TIN_CONTENT_VIEW_CORE_CLASS,
            methodName = "enableBlurEffectOnToolbar",
            parameterTypes = listOf(
                "Lcom/sec/terrace/content/browser/TerraceBitmapLayer${'$'}BitmapLayer;",
                "I", "I", "I", "I", "I", "F", "I",
            ),
            returnType = "V",
        )
        nativeBlurMethod.addInstructions(
            0,
            """
                invoke-static/range {p1 .. p6}, Ldev/vortexnode/sbrowserx/extension/SBrowserXHooks;->adjustFloatingBlurRect(Ljava/lang/Object;IIIII)[I
                move-result-object v0
                if-eqz v0, :sbrowserx_no_float_blur
                const/4 v1, 0x0
                aget v2, v0, v1
                move/from16 p2, v2
                const/4 v1, 0x1
                aget v2, v0, v1
                move/from16 p3, v2
                const/4 v1, 0x2
                aget v2, v0, v1
                move/from16 p4, v2
                const/4 v1, 0x3
                aget v2, v0, v1
                move/from16 p5, v2
                const/4 v1, 0x4
                aget v2, v0, v1
                move/from16 p6, v2
                :sbrowserx_no_float_blur
                invoke-static/range {p7 .. p7}, Ldev/vortexnode/sbrowserx/extension/SBrowserXHooks;->adjustToolbarBlurRadius(F)F
                move-result p7
                invoke-static/range {p8 .. p8}, Ldev/vortexnode/sbrowserx/extension/SBrowserXHooks;->adjustToolbarBlurTintColor(I)I
                move-result p8
            """.trimIndent(),
        )

        // 7b. HideToolbarHandlerFocusOneUi9.onThemeColorChanged(SBrowserTabDelegate)V (.registers 2; zero new locals)
        // Re-applies GPU blur in Focus mode when navigating from QuickAccess to a live web page without height change.
        val focusThemeChanged = findMethodOrThrow(
            classType = HIDE_TOOLBAR_HANDLER_FOCUS_ONEUI9_CLASS,
            methodName = "onThemeColorChanged",
            parameterTypes = listOf("Lcom/sec/android/app/sbrowser/common/model/sbrowser_tab/SBrowserTabDelegate;"),
            returnType = "V",
        )
        val focusThemeInsns = focusThemeChanged.implementation?.instructions
            ?: error("Missing instructions in HideToolbarHandlerFocusOneUi9.onThemeColorChanged")
        focusThemeChanged.addInstructions(
            focusThemeInsns.size - 1,
            """
                invoke-static {p0, p1}, Ldev/vortexnode/sbrowserx/extension/SBrowserXHooks;->ensureFocusFloatingBlur(Ljava/lang/Object;Ljava/lang/Object;)V
            """.trimIndent(),
        )

        // 7c. HideToolbarHandlerFocusOneUi9.onBottomBarVisibilityChanged(SBrowserTabDelegate, Z)V (.registers 5; zero new locals)
        // Re-applies GPU blur in Focus mode when bottom controls become visible on a live web page.
        val focusBbVis = findMethodOrThrow(
            classType = HIDE_TOOLBAR_HANDLER_FOCUS_ONEUI9_CLASS,
            methodName = "onBottomBarVisibilityChanged",
            parameterTypes = listOf(
                "Lcom/sec/android/app/sbrowser/common/model/sbrowser_tab/SBrowserTabDelegate;",
                "Z",
            ),
            returnType = "V",
        )
        val focusBbVisInsns = focusBbVis.implementation?.instructions
            ?: error("Missing instructions in HideToolbarHandlerFocusOneUi9.onBottomBarVisibilityChanged")
        focusBbVis.addInstructions(
            focusBbVisInsns.size - 1,
            """
                if-eqz p2, :sbrowserx_skip_focus_blur_vis
                invoke-static {p0, p1}, Ldev/vortexnode/sbrowserx/extension/SBrowserXHooks;->ensureFocusFloatingBlur(Ljava/lang/Object;Ljava/lang/Object;)V
                :sbrowserx_skip_focus_blur_vis
                nop
            """.trimIndent(),
        )

        // 7d. HideToolbarHandlerFocus.onNativePageVisibilityChanged(SBrowserTabDelegate, Z)V (.registers 3; zero new locals)
        // Fires every time the user leaves QuickAccess for a live webpage (visible == false) even when Focus control heights stay unchanged.
        val focusNativeVis = findMethodOrThrow(
            classType = HIDE_TOOLBAR_HANDLER_FOCUS_CLASS,
            methodName = "onNativePageVisibilityChanged",
            parameterTypes = listOf(
                "Lcom/sec/android/app/sbrowser/common/model/sbrowser_tab/SBrowserTabDelegate;",
                "Z",
            ),
            returnType = "V",
        )
        focusNativeVis.addInstructions(
            0,
            """
                if-nez p2, :sbrowserx_skip_focus_blur_native
                invoke-static {p0, p1}, Ldev/vortexnode/sbrowserx/extension/SBrowserXHooks;->ensureFocusFloatingBlur(Ljava/lang/Object;Ljava/lang/Object;)V
                :sbrowserx_skip_focus_blur_native
                nop
            """.trimIndent(),
        )

        // 7e. HideToolbarHandlerFocus.onShow(SBrowserTabDelegate)V (.registers 2; p0/p1 intact before return-void)
        // Fires right after enableBottomBitmapLayer(tab) when showing or switching tabs in Focus layout.
        val focusOnShow = findMethodOrThrow(
            classType = HIDE_TOOLBAR_HANDLER_FOCUS_CLASS,
            methodName = "onShow",
            parameterTypes = listOf(
                "Lcom/sec/android/app/sbrowser/common/model/sbrowser_tab/SBrowserTabDelegate;",
            ),
            returnType = "V",
        )
        val focusOnShowInsns = focusOnShow.implementation?.instructions
            ?: error("Missing instructions in HideToolbarHandlerFocus.onShow")
        focusOnShow.addInstructions(
            focusOnShowInsns.size - 1,
            """
                invoke-static {p0, p1}, Ldev/vortexnode/sbrowserx/extension/SBrowserXHooks;->ensureFocusFloatingBlur(Ljava/lang/Object;Ljava/lang/Object;)V
            """.trimIndent(),
        )

        // 7f. HideToolbarHandlerCompact.disableTopBitmapLayer(SBrowserTabDelegate)V (.registers 4; v0 free at index 0)
        // Preserves Chromium BITMAP_LAYER_TOPBAR for native status bar GPU blur in Compact mode when Floating Nav Bar is ON.
        val compactDisableTop = findMethodOrThrow(
            classType = HIDE_TOOLBAR_HANDLER_COMPACT_CLASS,
            methodName = "disableTopBitmapLayer",
            parameterTypes = listOf(
                "Lcom/sec/android/app/sbrowser/common/model/sbrowser_tab/SBrowserTabDelegate;",
            ),
            returnType = "V",
        )
        compactDisableTop.addInstructions(
            0,
            """
                invoke-static {p0}, Ldev/vortexnode/sbrowserx/extension/SBrowserXHooks;->shouldKeepCompactTopBlurLayer(Ljava/lang/Object;)Z
                move-result v0
                if-eqz v0, :sbrowserx_compact_disable_top
                return-void
                :sbrowserx_compact_disable_top
                nop
            """.trimIndent(),
        )

        // 7g. HideToolbarHandlerCompact.enableBlurEffectOnToolbar(SBrowserTabDelegate)V (.registers 12; p0/p1 intact before return-void)
        // Enables native Chromium BITMAP_LAYER_TOPBAR GPU blur + status gradient bitmap in Compact mode (1:1 with Focus).
        val compactEnableBlur = findMethodOrThrow(
            classType = HIDE_TOOLBAR_HANDLER_COMPACT_CLASS,
            methodName = "enableBlurEffectOnToolbar",
            parameterTypes = listOf(
                "Lcom/sec/android/app/sbrowser/common/model/sbrowser_tab/SBrowserTabDelegate;",
            ),
            returnType = "V",
        )
        val compactEnableBlurInsns = compactEnableBlur.implementation?.instructions
            ?: error("Missing instructions in HideToolbarHandlerCompact.enableBlurEffectOnToolbar")
        compactEnableBlur.addInstructions(
            compactEnableBlurInsns.size - 1,
            """
                invoke-static {p0, p1}, Ldev/vortexnode/sbrowserx/extension/SBrowserXHooks;->applyCompactStatusBarBlur(Ljava/lang/Object;Ljava/lang/Object;)V
            """.trimIndent(),
        )

        // 7h. HideToolbarHandlerCompact.onShow(SBrowserTabDelegate)V (.registers 2; p0/p1 intact before return-void)
        val compactOnShow = findMethodOrThrow(
            classType = HIDE_TOOLBAR_HANDLER_COMPACT_CLASS,
            methodName = "onShow",
            parameterTypes = listOf(
                "Lcom/sec/android/app/sbrowser/common/model/sbrowser_tab/SBrowserTabDelegate;",
            ),
            returnType = "V",
        )
        val compactOnShowInsns = compactOnShow.implementation?.instructions
            ?: error("Missing instructions in HideToolbarHandlerCompact.onShow")
        compactOnShow.addInstructions(
            compactOnShowInsns.size - 1,
            """
                invoke-static {p0, p1}, Ldev/vortexnode/sbrowserx/extension/SBrowserXHooks;->applyCompactStatusBarBlur(Ljava/lang/Object;Ljava/lang/Object;)V
            """.trimIndent(),
        )

        // 7i. HideToolbarHandlerCompact.onNativePageVisibilityChanged(SBrowserTabDelegate, Z)V (.registers 3; zero new locals)
        val compactNativeVis = findMethodOrThrow(
            classType = HIDE_TOOLBAR_HANDLER_COMPACT_CLASS,
            methodName = "onNativePageVisibilityChanged",
            parameterTypes = listOf(
                "Lcom/sec/android/app/sbrowser/common/model/sbrowser_tab/SBrowserTabDelegate;",
                "Z",
            ),
            returnType = "V",
        )
        compactNativeVis.addInstructions(
            0,
            """
                if-nez p2, :sbrowserx_compact_native_skip
                invoke-static {p0, p1}, Ldev/vortexnode/sbrowserx/extension/SBrowserXHooks;->applyCompactStatusBarBlur(Ljava/lang/Object;Ljava/lang/Object;)V
                :sbrowserx_compact_native_skip
                nop
            """.trimIndent(),
        )

        // 7j. HideToolbarHandlerCompact.onThemeColorChanged(SBrowserTabDelegate)V (.registers 2; p0/p1 intact before return-void)
        val compactThemeChanged = findMethodOrThrow(
            classType = HIDE_TOOLBAR_HANDLER_COMPACT_CLASS,
            methodName = "onThemeColorChanged",
            parameterTypes = listOf(
                "Lcom/sec/android/app/sbrowser/common/model/sbrowser_tab/SBrowserTabDelegate;",
            ),
            returnType = "V",
        )
        val compactThemeInsns = compactThemeChanged.implementation?.instructions
            ?: error("Missing instructions in HideToolbarHandlerCompact.onThemeColorChanged")
        compactThemeChanged.addInstructions(
            compactThemeInsns.size - 1,
            """
                invoke-static {p0, p1}, Ldev/vortexnode/sbrowserx/extension/SBrowserXHooks;->applyCompactStatusBarBlur(Ljava/lang/Object;Ljava/lang/Object;)V
            """.trimIndent(),
        )

        // 8. ToolbarLayout.updateTextFieldBackground(ThemeParam)V (.locals 2)
        // Before return-void, p0 holds LocationBar: applies independent glass alpha to the URL bar capsule.
        val urlBgMethod = findMethodOrThrow(
            classType = TOOLBAR_LAYOUT_CLASS,
            methodName = "updateTextFieldBackground",
            parameterTypes = listOf("Lcom/sec/android/app/sbrowser/common/toolbar/ThemeParam;"),
            returnType = "V",
        )
        val urlBgInsns = urlBgMethod.implementation?.instructions
            ?: error("Missing instructions in updateTextFieldBackground")
        urlBgMethod.addInstructions(
            urlBgInsns.size - 1,
            """
                invoke-static {p0}, Ldev/vortexnode/sbrowserx/extension/SBrowserXHooks;->applyUrlBarGlassStyle(Ljava/lang/Object;)V
            """.trimIndent(),
        )

        // 9. ToolbarBackgroundDrawable.setBackgroundColor(I)V (.locals 0)
        // Applies independent Compact floating-pill translucency and AMOLED black tint.
        val compactBgMethod = findMethodOrThrow(
            classType = TOOLBAR_BG_DRAWABLE_CLASS,
            methodName = "setBackgroundColor",
            parameterTypes = listOf("I"),
            returnType = "V",
        )
        compactBgMethod.addInstructions(
            0,
            """
                invoke-static {p1}, Ldev/vortexnode/sbrowserx/extension/SBrowserXHooks;->adjustCompactBarColor(I)I
                move-result p1
            """.trimIndent(),
        )

        // 10. MoreMenuHandler.showMoreMenuDialog(Z)V (.locals 3)
        // Before return-void, p0 holds mMoreMenuDialog (AppCompatDialog / Dialog).
        val moreMenuShowMethod = findMethodOrThrow(
            classType = MORE_MENU_HANDLER_CLASS,
            methodName = "showMoreMenuDialog",
            parameterTypes = listOf("Z"),
            returnType = "V",
        )
        val moreMenuInsns = moreMenuShowMethod.implementation?.instructions
            ?: error("Missing instructions in showMoreMenuDialog")
        moreMenuShowMethod.addInstructions(
            moreMenuInsns.size - 1,
            """
                invoke-static {p0}, Ldev/vortexnode/sbrowserx/extension/SBrowserXHooks;->applyMoreMenuGlassStyle(Landroid/app/Dialog;)V
            """.trimIndent(),
        )

        // 11. MoreMenuRecyclerAdapter.onBindViewHolder(Landroidx/recyclerview/widget/p1;I)V
        // Enhances menu text/icon crispness (sans-serif-medium & pure high-contrast tint) to match the address bar.
        val menuBindMethod = findMethodOrThrow(
            classType = MORE_MENU_ADAPTER_CLASS,
            methodName = "onBindViewHolder",
            parameterTypes = listOf("Landroidx/recyclerview/widget/p1;", "I"),
            returnType = "V",
        )
        val menuBindInsns = menuBindMethod.implementation?.instructions
            ?: error("Missing instructions in MoreMenuRecyclerAdapter.onBindViewHolder")
        menuBindMethod.addInstructions(
            menuBindInsns.size - 1,
            """
                invoke-static {p1}, Ldev/vortexnode/sbrowserx/extension/SBrowserXHooks;->enhanceMoreMenuItemCrispness(Ljava/lang/Object;)V
            """.trimIndent(),
        )

        // 12. ExtensionContainerPopupWindow.show()Z
        // Match the Extensions popup appearance (AMOLED/dark glass, transparency & blur) 1-to-1 with MoreMenu.
        val extPopupShow = findMethodOrThrow(
            classType = "Lcom/sec/android/app/sbrowser/extensions/ExtensionContainerPopupWindow;",
            methodName = "show",
            parameterTypes = emptyList(),
            returnType = "Z",
        )
        val extPopupInsns = extPopupShow.implementation?.instructions
            ?: error("Missing instructions in ExtensionContainerPopupWindow.show")
        var extPopupPatched = false
        for (i in extPopupInsns.indices) {
            val mRef = (extPopupInsns[i] as? ReferenceInstruction)?.reference as? MethodReference ?: continue
            if (mRef.name == "showAtLocation") {
                extPopupShow.addInstructions(
                    i,
                    """
                        invoke-static {p0}, Ldev/vortexnode/sbrowserx/extension/SBrowserXHooks;->applyExtensionsPopupGlassStyle(Ljava/lang/Object;)V
                    """.trimIndent(),
                )
                extPopupPatched = true
                break
            }
        }
        check(extPopupPatched) { "Failed to locate showAtLocation in ExtensionContainerPopupWindow.show" }

        // 13. AppMenu.getOptionMenuBadgeCount()I (.locals 2)
        // Hides the persistent orange notification dot on the bottom-right More (⋮) button.
        findMethodOrThrow(
            classType = "Lcom/sec/android/app/sbrowser/main_view/menu/AppMenu;",
            methodName = "getOptionMenuBadgeCount",
            parameterTypes = emptyList(),
            returnType = "I",
        ).addInstructions(
            0,
            """
                const/4 v0, 0x0
                return v0
            """.trimIndent(),
        )

        // 14. SplashScreenThemeUpdater.getSplashScreenThemeId(ZZ)I
        // Always apply SplashScreenTheme.Dark whenever appDarkMode is enabled (even if systemNightTheme is false/true),
        // selecting p0 for static methods and p1 for instance methods to avoid checking the wrong boolean register.
        val splashThemeMethod = findMethodOrThrow(
            classType = "Lcom/sec/android/app/sbrowser/common/device/SplashScreenThemeUpdater;",
            methodName = "getSplashScreenThemeId",
            parameterTypes = listOf("Z", "Z"),
            returnType = "I",
        )
        val darkModeReg = if (AccessFlags.STATIC.isSet(splashThemeMethod.accessFlags)) "p0" else "p1"
        splashThemeMethod.addInstructions(
            0,
            """
                if-eqz $darkModeReg, :sbx_not_dark
                sget $darkModeReg, Lcom/sec/android/app/sbrowser/R${'$'}style;->SplashScreenTheme_Dark:I
                return $darkModeReg
                :sbx_not_dark
                const/4 $darkModeReg, 0x0
                return $darkModeReg
            """.trimIndent(),
        )

        // 15. Bottombar.updateHeight()V (.registers 2; p0 intact before return-void)
        // Applies optional Floating Navigation Bar margins and inner height without altering Golden Blur when OFF.
        val bbUpdateHeight = findMethodOrThrow(
            classType = BOTTOMBAR_CLASS,
            methodName = "updateHeight",
            parameterTypes = emptyList(),
            returnType = "V",
        )
        val bbUpdateHeightInsns = bbUpdateHeight.implementation?.instructions
            ?: error("Missing instructions in Bottombar.updateHeight")
        bbUpdateHeight.addInstructions(
            bbUpdateHeightInsns.size - 1,
            """
                invoke-static {p0}, Ldev/vortexnode/sbrowserx/extension/SBrowserXHooks;->applyFloatingBottombarLayout(Landroid/view/View;)V
            """.trimIndent(),
        )

        // 15b. Bottombar.updateBottombarLayout()V (.registers 4; p0 intact before return-void)
        // Re-applies Floating Navigation Bar container height after MainViewPhone.addBottombar() resets LayoutParams.
        val bbUpdateLayout = findMethodOrThrow(
            classType = BOTTOMBAR_CLASS,
            methodName = "updateBottombarLayout",
            parameterTypes = emptyList(),
            returnType = "V",
        )
        val bbUpdateLayoutInsns = bbUpdateLayout.implementation?.instructions
            ?: error("Missing instructions in Bottombar.updateBottombarLayout")
        bbUpdateLayout.addInstructions(
            bbUpdateLayoutInsns.size - 1,
            """
                invoke-static {p0}, Ldev/vortexnode/sbrowserx/extension/SBrowserXHooks;->applyFloatingBottombarLayout(Landroid/view/View;)V
            """.trimIndent(),
        )

        // 15c. Bottombar.onDecorFitsSystemWindowsChanged(Z)V (.registers 2; p0 intact before return-void)
        // Intercepts direct calls to private updateHeight(Z) triggered by MainViewWindow insets changes.
        val bbDecorFits = findMethodOrThrow(
            classType = BOTTOMBAR_CLASS,
            methodName = "onDecorFitsSystemWindowsChanged",
            parameterTypes = listOf("Z"),
            returnType = "V",
        )
        val bbDecorFitsInsns = bbDecorFits.implementation?.instructions
            ?: error("Missing instructions in Bottombar.onDecorFitsSystemWindowsChanged")
        bbDecorFits.addInstructions(
            bbDecorFitsInsns.size - 1,
            """
                invoke-static {p0}, Ldev/vortexnode/sbrowserx/extension/SBrowserXHooks;->applyFloatingBottombarLayout(Landroid/view/View;)V
            """.trimIndent(),
        )

        // 15d. Bottombar.getFixedHeight()I (.registers 3; return v0 at final index)
        // Ensures MainViewPhone.onPostInflation and updateBottombarLayout include floating bottom gap.
        val bbFixedHeight = findMethodOrThrow(
            classType = BOTTOMBAR_CLASS,
            methodName = "getFixedHeight",
            parameterTypes = emptyList(),
            returnType = "I",
        )
        val bbFixedHeightInsns = bbFixedHeight.implementation?.instructions
            ?: error("Missing instructions in Bottombar.getFixedHeight")
        val bbFixedRetIdx = bbFixedHeightInsns.indexOfLast { it.opcode == Opcode.RETURN }
        check(bbFixedRetIdx >= 0) { "No return instruction found in Bottombar.getFixedHeight" }
        val bbFixedRetReg = (bbFixedHeightInsns.elementAt(bbFixedRetIdx) as OneRegisterInstruction).registerA
        bbFixedHeight.addInstructions(
            bbFixedRetIdx,
            """
                invoke-static {v$bbFixedRetReg}, Ldev/vortexnode/sbrowserx/extension/SBrowserXHooks;->adjustFloatingBottombarHeight(I)I
                move-result v$bbFixedRetReg
            """.trimIndent(),
        )

        // 15e. Bottombar.getVisibleHeight()I (.registers 2; final return p0 when mIsEnabled == true)
        // Keeps HideToolbarHandler mBottomControlsHeight synchronized with floating bottombar + nav gap.
        val bbVisibleHeight = findMethodOrThrow(
            classType = BOTTOMBAR_CLASS,
            methodName = "getVisibleHeight",
            parameterTypes = emptyList(),
            returnType = "I",
        )
        val bbVisibleHeightInsns = bbVisibleHeight.implementation?.instructions
            ?: error("Missing instructions in Bottombar.getVisibleHeight")
        val bbVisibleRetIdx = bbVisibleHeightInsns.indexOfLast { it.opcode == Opcode.RETURN }
        check(bbVisibleRetIdx >= 0) { "No return instruction found in Bottombar.getVisibleHeight" }
        bbVisibleHeight.addInstructions(
            bbVisibleRetIdx,
            """
                invoke-static {p0}, Ldev/vortexnode/sbrowserx/extension/SBrowserXHooks;->adjustFloatingBottombarHeight(I)I
                move-result p0
            """.trimIndent(),
        )

        // 16. Bottombar.setBackground(ThemeParam, Z, Z)V (.registers 5; p0 intact before return-void)
        // Moves rounded glass background onto inner mBottombarMainLayout when Floating Navigation Bar is ON.
        val bbSetBg = findMethodOrThrow(
            classType = BOTTOMBAR_CLASS,
            methodName = "setBackground",
            parameterTypes = listOf("Lcom/sec/android/app/sbrowser/common/toolbar/ThemeParam;", "Z", "Z"),
            returnType = "V",
        )
        val bbSetBgInsns = bbSetBg.implementation?.instructions
            ?: error("Missing instructions in Bottombar.setBackground")
        bbSetBg.addInstructions(
            bbSetBgInsns.size - 1,
            """
                invoke-static {p0}, Ldev/vortexnode/sbrowserx/extension/SBrowserXHooks;->applyFloatingBottombarBackground(Landroid/view/View;)V
            """.trimIndent(),
        )

        // 17. Toolbar.setGradientBackground(I)V (.registers 3; p0 intact before return-void)
        // Moves rounded glass background onto inner mOuterLayout when Floating Navigation Bar is ON.
        val tbSetGradBg = findMethodOrThrow(
            classType = TOOLBAR_CLASS,
            methodName = "setGradientBackground",
            parameterTypes = listOf("I"),
            returnType = "V",
        )
        val tbSetGradBgInsns = tbSetGradBg.implementation?.instructions
            ?: error("Missing instructions in Toolbar.setGradientBackground")
        tbSetGradBg.addInstructions(
            tbSetGradBgInsns.size - 1,
            """
                invoke-static {p0}, Ldev/vortexnode/sbrowserx/extension/SBrowserXHooks;->applyFloatingToolbarLayoutAndBackground(Landroid/view/View;)V
            """.trimIndent(),
        )

        // 17b. Toolbar.setBackground(ThemeParam, Z, Z)Z (p0 intact before every return p2)
        // Catches setBackgroundColor(I) path that bypasses setGradientBackground(I) in Focus (Bottom) mode.
        val tbSetBg = findMethodOrThrow(
            classType = TOOLBAR_CLASS,
            methodName = "setBackground",
            parameterTypes = listOf("Lcom/sec/android/app/sbrowser/common/toolbar/ThemeParam;", "Z", "Z"),
            returnType = "Z",
        )
        val tbSetBgInsns = tbSetBg.implementation?.instructions
            ?: error("Missing instructions in Toolbar.setBackground")
        val tbSetBgReturnIndices = tbSetBgInsns.mapIndexedNotNull { idx, insn ->
            if (insn.opcode.name == "return") idx else null
        }.reversed()
        check(tbSetBgReturnIndices.isNotEmpty()) { "No return instructions found in Toolbar.setBackground" }
        for (retIdx in tbSetBgReturnIndices) {
            tbSetBg.addInstructions(
                retIdx,
                """
                    invoke-static {p0}, Ldev/vortexnode/sbrowserx/extension/SBrowserXHooks;->applyFloatingToolbarLayoutAndBackground(Landroid/view/View;)V
                """.trimIndent(),
            )
        }

        // 18. Toolbar.updateToolbarLayout()V (.registers 2; p0 intact before return-void)
        // Keeps floating margins synchronized on layout/orientation/mode changes.
        val tbUpdateLayout = findMethodOrThrow(
            classType = TOOLBAR_CLASS,
            methodName = "updateToolbarLayout",
            parameterTypes = emptyList(),
            returnType = "V",
        )
        val tbUpdateLayoutInsns = tbUpdateLayout.implementation?.instructions
            ?: error("Missing instructions in Toolbar.updateToolbarLayout")
        tbUpdateLayout.addInstructions(
            tbUpdateLayoutInsns.size - 1,
            """
                invoke-static {p0}, Ldev/vortexnode/sbrowserx/extension/SBrowserXHooks;->applyFloatingToolbarLayoutAndBackground(Landroid/view/View;)V
            """.trimIndent(),
        )

        // 19. NativePageToolbarBlur.updateBlur()V (p0 intact before return-void)
        // Applies rounded floating outlines & moves Start Page blurred LayerDrawable onto inner bar layouts.
        val nativeBlurUpdate = findMethodOrThrow(
            classType = "Lcom/sec/android/app/sbrowser/toolbar/blur/NativePageToolbarBlur;",
            methodName = "updateBlur",
            parameterTypes = emptyList(),
            returnType = "V",
        )
        val nativeBlurUpdateInsns = nativeBlurUpdate.implementation?.instructions
            ?: error("Missing instructions in NativePageToolbarBlur.updateBlur")
        val nativeBlurUpdateReturnIndices = nativeBlurUpdateInsns.mapIndexedNotNull { idx, insn ->
            if (insn.opcode.name == "return-void") idx else null
        }.reversed()
        check(nativeBlurUpdateReturnIndices.isNotEmpty()) { "No return-void instructions found in NativePageToolbarBlur.updateBlur" }
        for (retIdx in nativeBlurUpdateReturnIndices) {
            nativeBlurUpdate.addInstructions(
                retIdx,
                """
                    invoke-static {p0}, Ldev/vortexnode/sbrowserx/extension/SBrowserXHooks;->applyFloatingNativePageBlur(Ljava/lang/Object;)V
                """.trimIndent(),
            )
        }

        // 19b. NativePageToolbarBlur.lambda$new$1()Z (OnPreDrawListener: calls setCombinedBluredBackground / setBluredBitmapToToolbar / ToBottombar; p0 intact before return v1)
        val nativeBlurPreDraw = findMethodOrThrow(
            classType = "Lcom/sec/android/app/sbrowser/toolbar/blur/NativePageToolbarBlur;",
            methodName = "lambda\$new\$1",
            parameterTypes = emptyList(),
            returnType = "Z",
        )
        val nativeBlurPreDrawInsns = nativeBlurPreDraw.implementation?.instructions
            ?: error("Missing instructions in NativePageToolbarBlur.lambda\$new\$1")
        nativeBlurPreDraw.addInstructions(
            nativeBlurPreDrawInsns.size - 1,
            """
                invoke-static {p0}, Ldev/vortexnode/sbrowserx/extension/SBrowserXHooks;->applyFloatingNativePageBlur(Ljava/lang/Object;)V
            """.trimIndent(),
        )

        // 20. AppMenuHidden.doFinish(Z)V (.registers 4; v0 free at entry)
        // True universal exit bottleneck: called by onCloseInternetClicked (Bottombar exit icon), doExit, askExit, and CloseAllDialog.
        val doFinishMethod = findMethodOrThrow(
            classType = "Lcom/sec/android/app/sbrowser/main_view/menu/AppMenuHidden;",
            methodName = "doFinish",
            parameterTypes = listOf("Z"),
            returnType = "V",
        )
        doFinishMethod.addInstructions(
            0,
            """
                invoke-static {p0, p1}, Ldev/vortexnode/sbrowserx/extension/SBrowserXHooks;->interceptDoFinish(Ljava/lang/Object;Z)Z
                move-result v0
                if-eqz v0, :sbrowserx_stock_exit
                return-void
                :sbrowserx_stock_exit
                nop
            """.trimIndent(),
        )
    }
}
