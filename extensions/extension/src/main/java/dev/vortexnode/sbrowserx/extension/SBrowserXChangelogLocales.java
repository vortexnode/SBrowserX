package dev.vortexnode.sbrowserx.extension;

/**
 * Localized changelog, collapsible version history & first-install welcome strings for SBrowserX (20 languages).
 */
public final class SBrowserXChangelogLocales {
    private SBrowserXChangelogLocales() {}

    public static String getHistoryTitle(String lang) {
        if (lang == null) lang = "en";
        switch (lang) {
            case "ru": return "История предыдущих версий (нажмите, чтобы раскрыть)";
            case "uk": return "Історія попередніх версій (натисніть, щоб розгорнути)";
            case "es": return "Historial de versiones anteriores (toca para desplegar)";
            case "pt": return "Histórico de versões anteriores (toque para expandir)";
            case "de": return "Verlauf früherer Versionen (zum Aufklappen tippen)";
            case "fr": return "Historique des versions précédentes (appuyer pour déplier)";
            case "it": return "Cronologia versioni precedenti (tocca per espandere)";
            case "pl": return "Historia poprzednich wersji (dotknij, aby rozwinąć)";
            case "tr": return "Önceki sürümlerin geçmişi (genişletmek için dokunun)";
            case "ar": return "سجل الإصدارات السابقة (اضغط للتوسيع)";
            case "fa": return "تاریخچه نسخه‌های قبلی (برای باز شدن ضربه بزنید)";
            case "hi": return "पिछले संस्करणों का इतिहास (खोलने के लिए टैप करें)";
            case "zh": return "历史版本记录（点击展开）";
            case "ja": return "過去のバージョン履歴（タップで展開）";
            case "ko": return "이전 버전 기록 (탭하여 펼치기)";
            case "id": return "Riwayat versi sebelumnya (ketuk untuk membuka)";
            case "vi": return "Lịch sử các phiên bản trước (chạm để mở rộng)";
            case "nl": return "Geschiedenis van eerdere versies (tik om uit te klappen)";
            case "sw": return "Historia ya matoleo yaliyopita (gusa kufungua)";
            default: return "Previous versions (tap to expand)";
        }
    }

    public static String[][] getHistory(String lang) {
        if ("ru".equals(lang)) {
            return new String[][] {
                {
                    "v1.5.2",
                    "Стекло дополнений, нативные тумблеры One UI, Галерея и бэкап расширений",
                    "• Независимый тумблер и ползунок прозрачности окна дополнений, контрастные иконки и единые штатные тумблеры One UI на всех экранах.\n\n• Верхний отступ стартовой страницы увеличен до 54dp, выбор обоев переведён напрямую на Галерею.\n\n• Локальный и Google Drive бэкапы теперь сохраняют и восстанавливают установленные расширения Chrome."
                },
                {
                    "v1.5.1",
                    "Перетаскивание на стартовой как в One UI, округлые фавиконки и память яркости плеера",
                    "• Свободное перетаскивание ярлыков и папок по сетке, перенос сайтов в папки и обратно одним движением.\n\n• Единые округлые фавиконки и многоуровневая подгрузка иконок для сложных сайтов и зеркал.\n\n• Запоминание яркости в полноэкранном видеоплеере, ускорение открытия клавиатуры и исправление плавающего окна на HyperOS 3.1. Закрыты issues: #45, #46, #48, #49."
                },
                {
                    "v1.5.0",
                    "Оптимизация фоновых процессов, стеклянная иконка и кнопка «Домой»",
                    "• Отключены остаточные фоновые запросы и неиспользуемые сервисы Samsung для более быстрого запуска и экономии батареи.\n\n• Добавлена полупрозрачная стеклянная иконка приложения (выбирается при патче в Morphe Manager).\n\n• Исправлено долгое нажатие на кнопку «Домой» при любом имени пакета. Закрыт issue #43."
                },
                {
                    "v1.4.9",
                    "Установка сайтов как приложений (WebAPK) и системное имя браузера",
                    "• Полноценная автономная установка любых сайтов как отдельных Android-приложений (включая YouTube) прямо на устройстве, с тёмным экраном запуска без белых вспышек.\n\n• Исправлено системное отображение пользовательского имени приложения во всех списках Android и устранён сбой в настройках."
                },
                {
                    "v1.4.8",
                    "Video Assistant Pro, плавный зум и стабильность компактной панели",
                    "• Полноэкранный видеоплеер получил 11 скоростей от 0.25x до 4.0x, ускорение 2.0x по удержанию пальца, скачивание видео и потоков, открытие во внешнем плеере, скриншот кадра, повтор и таймер сна.\n\n• Убраны микрофризы при зуме щипком и прокрутке, а компактная адресная панель больше не пропадает после сворачивания и закрытия мини-окна видео. Закрыты issues: #6, #26, #40."
                },
                {
                    "v1.4.7",
                    "Папки на стартовой в стиле One UI, палитра цветов и долгое нажатие",
                    "• Полноценные папки для ярлыков на стартовой странице в стиле One UI 8.5/9 с переносом сайтов, изменением порядка и автосохранением в локальный и Google Drive бэкап.\n\n• Палитра One UI для каждой папки (образцы, 2D-спектр, прозрачность, Hex, RGB, 5 недавних цветов и сброс) и быстрое меню по долгому нажатию на свободное место стартовой.\n\n• Адаптивное светлое и тёмное стекло, векторные иконки One UI и обновлённое окно редактирования ярлыка. Закрыт issue #10."
                },
                {
                    "v1.4.6",
                    "Виджет погоды Hero, принудительный режим чтения, масштаб сайтов и закрытие последней вкладки",
                    "• Обновлён виджет погоды Hero с векторными иконками и опцией динамического фона, выровнена единая ширина элементов стартовой.\n\n• Добавлены принудительный режим чтения на любых сайтах, закрытие последней вкладки на стартовую и индивидуальный масштаб для каждого домена с сохранением в бэкап.\n\n• Выполнено полное дублирование настроек и бирюзовые индикаторы новинок. Закрыты issues: #24, #25, #32, #35."
                },
                {
                    "v1.4.5",
                    "Стартовая страница, погода, обои Samsung и стабильность расширений",
                    "• Верхняя поисковая строка в стандартном макете, живое переключение на стоковую стартовую Samsung и выбор «Обои и цвета Samsung».\n\n• Почасовой и дневной прогноз в крупном виджете погоды.\n\n• Исправлен краш при фоновом обновлении расширений, возвращён блюр статус-бара и улучшено светлое стекло. Закрыты issues: #16, #18, #19, #23."
                },
                {
                    "v1.4.4",
                    "Нативный тёмный режим Chromium, ярлыки в адресной строке и One UI 8",
                    "• Нативный тёмный режим Chromium Blink CIELAB без тонированного шейдера Samsung (VAX) и вуали NightDim + чистый AMOLED #000000.\n\n• Встроена защита иконок и логотипов, добавлены ярлыки в адресной строке и опциональный патч Dark Mode: Auto High Contrast.\n\n• Нативные тумблеры One UI 8 и бирюзовые точки новинок. Закрыты issues: #12, #14, #16, #17, #20."
                },
                {
                    "v1.4.3",
                    "Режим чтения в Custom Tabs и умный блюр",
                    "• Полноценный режим чтения во встроенных вкладках (Telegram, WhatsApp, Discord, Gmail и др.) с матовой панелью One UI.\n\n• Мгновенный запуск с чистой стартовой страницы без мигания прошлого сайта и плотный фон меню «...» без аппаратного размытия."
                },
                {
                    "v1.4.2",
                    "Ручной переключатель темы сайтов и стабильность стартовой",
                    "• Исправлено мгновенное переключение «Светлый/Тёмный» из меню «...» и добавлена защита логотипов в тёмной теме.\n\n• Улучшена читаемость панели «Дополнения» и работа с фоном."
                },
                {
                    "v1.4.1",
                    "Нативная стартовая страница и 3 стиля погоды",
                    "• Полностью нативная стартовая страница без мигания с бесшовными обоями в компактном режиме.\n\n• 3 стиля виджета погоды Open-Meteo, живые ползунки размера плиток, отступа и прозрачности стекла."
                }
            };
        }
        if ("uk".equals(lang)) {
            return new String[][] {
                {
                    "v1.5.2",
                    "Скло доповнень, нативні тумблери One UI, Галерея та бекап розширень",
                    "• Незалежний тумблер і повзунок прозорості вікна доповнень, контрастні іконки та єдині штатні тумблери One UI на всіх екранах.\n\n• Верхній відступ стартової сторінки збільшено до 54dp, вибір шпалер переведено напряму на Галерею.\n\n• Локальний та Google Drive бекапи тепер зберігають і відновлюють встановлені розширення Chrome."
                },
                {
                    "v1.5.0",
                    "Оптимізація фонових процесів, скляна іконка та кнопка «Додому»",
                    "• Вимкнено залишкові фонові запити та невикористовувані сервіси Samsung для швидшого запуску й економії заряду.\n\n• Додано напівпрозору скляну іконку програми (обирається під час патчу в Morphe Manager).\n\n• Виправлено довге натискання на кнопку «Додому» з будь-яким іменем пакета. Закрито issue #43."
                },
                {
                    "v1.4.9",
                    "Встановлення сайтів як програм (WebAPK) і системна назва браузера",
                    "• Повноцінне автономне встановлення будь-яких сайтів як окремих Android-програм (зокрема YouTube) прямо на пристрої з темним екраном запуску без білих спалахів.\n\n• Виправлено системне відображення власної назви браузера в усіх списках Android та усунуто збій у налаштуваннях."
                },
                {
                    "v1.4.8",
                    "Video Assistant Pro, плавний зум і стабільність компактної панелі",
                    "• Повноекранний відеоплеєр отримав 11 швидкостей від 0.25x до 4.0x, прискорення 2.0x при утриманні пальця, завантаження відео, зовнішній плеєр, знімок кадру, повтор і таймер сну.\n\n• Прибрано мікрофризи під час зуму щипком і прокрутки, а компактна адресна панель більше не зникає після згортання та закриття міні-вікна відео. Закрито issues: #6, #26, #40."
                },
                {
                    "v1.4.7",
                    "Папки на стартовій у стилі One UI, палітра кольорів і довге натискання",
                    "• Повноцінні папки для ярликів на стартовій у стилі One UI 8.5/9 з автозбереженням у локальний і Google Drive бекап.\n\n• Палітра One UI для кожної папки та швидке меню за довгим натисканням на вільне місце стартової.\n\n• Адаптивне світле і темне скло та векторні іконки One UI. Закрито issue #10."
                },
                {
                    "v1.4.6",
                    "Віджет погоди Hero, примусовий режим читання, масштаб сайтів і закриття останньої вкладки",
                    "• Оновлено віджет погоди Hero з векторними іконками та опцією динамічного фону, вирівняно ширину елементів стартової.\n\n• Додано примусовий режим читання на будь-яких сайтах, закриття останньої вкладки на стартову та індивідуальний масштаб для кожного домену з бекапом.\n\n• Повне дублювання налаштувань і бірюзові індикатори. Закрито issues: #24, #25, #32, #35."
                },
                {
                    "v1.4.5",
                    "Стартова сторінка, погода, шпалери Samsung і стабільність розширень",
                    "• Рядок пошуку в стандартному макеті, перемикач на рідну стартову Samsung і «Шпалери та кольори Samsung».\n\n• Погодинний та денний прогноз у великому віджеті погоди.\n\n• Виправлено збій під час фонового оновлення розширень, повернуто розмиття статус-бара. Закрито issues: #16, #18, #19, #23."
                },
                {
                    "v1.4.4",
                    "Нативний темний режим Chromium, ярлики в адресному рядку та One UI 8",
                    "• Нативний темний режим Chromium Blink CIELAB без шейдера Samsung (VAX) і NightDim + чистий AMOLED #000000.\n\n• Захист іконок вбудовано в основний патч темного режиму.\n\n• Ярлики в адресному рядку, опціональний патч Dark Mode: Auto High Contrast і системні перемикачі One UI 8. Закрито issues: #12, #14, #16, #17, #20."
                },
                {
                    "v1.4.3",
                    "Режим читання в Custom Tabs і розумне розмиття",
                    "• Режим читання у вбудованих вкладках (Telegram, WhatsApp, Discord тощо) із панеллю One UI.\n\n• Миттєвий чистий старт, дворядкові назви ярликів та щільний фон меню без апаратного розмиття."
                },
                {
                    "v1.4.2",
                    "Перемикач теми сайтів і стабільність",
                    "• Миттєве перемикання «Світлий/Темний» у меню «...» та захист іконок у темній темі."
                },
                {
                    "v1.4.1",
                    "Нативна стартова сторінка і 3 стилі погоди",
                    "• Повністю нативна стартова без спалахів, 3 стилі погоди Open-Meteo та живі повзунки налаштування."
                }
            };
        }
        return new String[][] {
            {
                "v1.5.2",
                "Extensions Glass, Native One UI Switches, Direct Gallery & Extension Backup",
                "• Independent toggle and transparency slider for the Extensions Popup, high-contrast action icons, and unified native One UI switches across all screens.\n\n• Default Start Page vertical grid top offset increased to 54dp, and wallpaper picker switched directly to Gallery.\n\n• Local and Google Drive backups now save and restore installed Chrome extensions."
            },
            {
                "v1.5.1",
                "One UI Start Page Drag-and-Drop, Rounded Favicons & Video Brightness Memory",
                "• Free drag-to-reorder for shortcuts and folders, plus continuous drag into and out of inline folders.\n\n• Uniform rounded favicons with multi-source fallback loader.\n\n• Fullscreen video player brightness memory, faster keyboard opening, and HyperOS 3.1 floating window fix. Closed issues: #45, #46, #48, #49."
            },
            {
                "v1.5.0",
                "Background optimization, translucent Glass icon & Home long-press",
                "• Disabled residual Samsung background telemetry, schedulers, and unused IPC services for faster startup and better battery life.\n\n• Added a translucent Glass app icon option in Morphe Manager.\n\n• Fixed long-pressing the Home button under any custom package name. Closed issue #43."
            },
            {
                "v1.4.9",
                "Install Websites as Standalone Apps (WebAPK) & Custom App Name Fix",
                "• Full on-device installation of any website as a standalone Android app (including YouTube) with a dark/AMOLED launch screen and zero white flashes.\n\n• Fixed system-wide custom app name display across Android Settings and Share menus, plus resolved a Settings crash."
            },
            {
                "v1.4.8",
                "Video Assistant Pro, smooth pinch-to-zoom & Compact Bar fix",
                "• Upgraded the fullscreen video player with 11 speeds (0.25x to 4.0x), hold-for-2x speed, smart video downloads, external player handoff, frame capture, loop, and sleep timer.\n\n• Eliminated pinch-to-zoom and scrolling micro-stutters and fixed the Compact address bar disappearing after returning from background or closing YouTube PiP. Closed issues: #6, #26, #40."
            },
            {
                "v1.4.7",
                "One UI Start Page folders, color picker & long-press menu",
                "• Full One UI 8.5/9 shortcut folders on the Start Page with moving, reordering, and automatic local & Google Drive backup.\n\n• Full One UI color picker per folder (swatches, 2D spectrum, opacity, Hex, RGB, 5 recent colors, reset) and a quick long-press menu on any empty space.\n\n• Adaptive light/dark glass dialogs and crisp One UI vector icons. Closed issue #10."
            },
            {
                "v1.4.6",
                "Hero weather redesign, Force Reader Mode, Per-Site Zoom & Close Last Tab to Start Page",
                "• Refreshed Hero weather card with vector icons, dynamic weather background toggle, and unified Start Page width.\n\n• Added Force Reader Mode, Close Last Tab to Start Page, and Per-Site Zoom with local and Google Drive backup.\n\n• Full settings parity and turquoise new-feature indicators. Closed issues: #24, #25, #32, #35."
            },
            {
                "v1.4.5",
                "Start Page, weather forecast, Samsung wallpapers & extension stability",
                "• Restored top search bar in standard layout, live toggle to stock Samsung Start Page and Samsung Wallpapers & Colors source.\n\n• Hourly & daily forecast in Hero weather widget.\n\n• Fixed background extension update crash, restored status bar blur and light glass readability. Closed issues: #16, #18, #19, #23."
            },
            {
                "v1.4.4",
                "Native Chromium Dark Mode, Address Bar Shortcuts & One UI 8",
                "• Native Chromium Blink CIELAB dark mode without Samsung's VAX tint or NightDim veil + True #000000 AMOLED.\n\n• Built-in icon and logo protection merged directly into the dark mode patch.\n\n• Optional Start Page shortcuts in the address bar, standalone Dark Mode: Auto High Contrast patch, and native One UI 8 switches. Closed issues: #12, #14, #16, #17, #20."
            },
            {
                "v1.4.3",
                "Custom Tabs Reader Mode & Smart Blur",
                "• Full Reader Mode inside Custom Tabs (Telegram, WhatsApp, Discord, Gmail, etc.) with a frosted One UI toolbar.\n\n• Instant clean Start Page launch without flashing the previous site and adaptive solid More menu fallback."
            },
            {
                "v1.4.2",
                "Manual Site Dark Mode Toggle & Start Page Stability",
                "• Instant Light/Dark switching from the '...' menu and icon/logo protection in Dark Mode."
            },
            {
                "v1.4.1",
                "Native Start Page & 3 Weather Styles",
                "• Rebuilt native zero-flicker Start Page, 3 Open-Meteo weather styles and live customization sliders."
            }
        };
    }

    public static String[] get(String lang) {
        if (lang == null) lang = "en";
        switch (lang) {
            case "ru": return new String[] {
                "Что нового в SBrowserX",
                "★ Боковое меню: два режима работы",
                "В этом обновлении оставлены только два стабильных режима работы бокового меню, а остальные экспериментальные изменения по его оформлению я временно откатил из-за нестабильности на разных устройствах.\n\n• Тумблер включён: штатное полупрозрачное боковое меню с живым размытием и без тёмной вуали на фоне.\n\n• Тумблер выключен: полностью штатное боковое меню браузера как в оригинале.\n\n• Ползунок прозрачности бокового меню убран, чтобы избежать искажений углов и рамок на части устройств. У окна дополнений свой ползунок прозрачности остался.",
                "Samsung Pass и автозаполнение",
                "• Предпринята ещё одна попытка заглушки фонового спама Samsung Pass у тех, у кого он выбран менеджером паролей по умолчанию: блокировка перенесена точечно на адресную строку и всплывающее окно поиска.\n\n• На самих сайтах возвращена проверенная логика автозаполнения: Bitwarden, 1Password, Proton Pass, KeePassDX и Google Менеджер паролей снова стабильно предлагают ввод паролей.",
                "",
                "",
                "От меня",
                "Проект разрабатывается и поддерживается полностью бесплатно, своими силами и в свободное время. Буду очень благодарен за понимание и терпение, если на исправления или новые идеи уходит чуть больше времени.\n\nЕсли вы нашли ошибку или хотите предложить новую функцию, лучше всего писать в Issues на GitHub: в соцсетях и чатах приходит слишком много уведомлений, поэтому там легко что-то упустить. Спасибо, что пользуетесь SBrowserX и помогаете делать его лучше! 😊",
                "Спасибо, всё понятно",
                "↓ Пролистайте список до конца",
                "",
                "",
            };
            case "uk": return new String[] {
                "Що нового в SBrowserX",
                "★ Бокове меню: два режими роботи",
                "У цьому оновленні залишено лише два стабільні режими роботи бокового меню, а решту експериментальних змін оформлення тимчасово відкочено через нестабільність на різних пристроях.\n\n• Тумблер увімкнено: штатне напівпрозоре бокове меню з живим розмиттям і без темної завіси на тлі.\n\n• Тумблер вимкнено: повністю штатне бокове меню браузера як в оригіналі.\n\n• Повзунок прозорості бокового меню прибрано, щоб уникнути спотворень кутів і рамок на частині пристроїв. У вікна доповнень власний повзунок прозорості залишився.",
                "Samsung Pass і автозаповнення",
                "• Зроблено ще одну спробу заглушити фоновий спам Samsung Pass у тих, у кого він обраний менеджером паролів за замовчуванням: блокування перенесено точково на адресний рядок і спливаюче вікно пошуку.\n\n• На самих сайтах повернуто перевірену логіку автозаповнення: Bitwarden, 1Password, Proton Pass, KeePassDX і Google Менеджер паролів знову стабільно пропонують введення паролів.",
                "",
                "",
                "Від мене",
                "Проєкт розробляється та підтримується повністю безкоштовно, власними силами й у вільний час. Буду дуже вдячний за розуміння і терпіння, якщо на виправлення чи нові ідеї йде трохи більше часу.\n\nЯкщо ви знайшли помилку або хочете запропонувати нову функцію, найкраще писати в Issues на GitHub: у соцмережах і чатах занадто багато сповіщень, тому там легко щось пропустити. Дякую, що користуєтеся SBrowserX і допомагаєте робити його кращим! 😊",
                "Дякую, все зрозуміло",
                "↓ Прогорніть список до кінця",
                "",
                "",
            };
            case "es": return new String[] {
                "Novedades en SBrowserX",
                "★ Menú lateral: dos modos estables",
                "Esta actualización mantiene dos modos estables para el menú lateral y revierte temporalmente los demás cambios experimentales de diseño por inestabilidad en algunos dispositivos.\n\n• Interruptor activado: menú lateral semitransparente original con desenfoque en vivo y sin el velo oscuro de fondo.\n\n• Interruptor desactivado: menú lateral totalmente original del navegador.\n\n• Se quitó el deslizador de transparencia del menú lateral; la ventana de complementos conserva el suyo.",
                "Samsung Pass y autocompletado",
                "• Nuevo intento de silenciar el spam en segundo plano de Samsung Pass cuando está configurado como gestor predeterminado: el bloqueo se limita ahora a la barra de direcciones y a la ventana de búsqueda.\n\n• Se restauró el comportamiento estable del autocompletado en sitios web para Bitwarden, 1Password, Proton Pass, KeePassDX y Google.",
                "",
                "",
                "De mi parte",
                "Este proyecto se desarrolla y mantiene totalmente gratis, por mi cuenta y en mi tiempo libre. Agradezco mucho tu comprensión y paciencia cuando las correcciones o nuevas ideas toman un poco más de tiempo.\n\nSi encuentras un error o quieres sugerir una función, el mejor lugar es GitHub Issues: en redes sociales y chats llegan demasiadas notificaciones y es fácil perder algo. ¡Gracias por usar SBrowserX y ayudar a mejorarlo! 😊",
                "Entendido, gracias",
                "↓ Desplázate hasta el final",
                "",
                "",
            };
            case "pt": return new String[] {
                "Novidades no SBrowserX",
                "★ Menu lateral: dois modos estáveis",
                "Esta atualização mantém dois modos estáveis para o menu lateral e reverte temporariamente as demais alterações experimentais devido à instabilidade em alguns dispositivos.\n\n• Interruptor ligado: menu lateral semitransparente padrão com desfoque ao vivo e sem o véu escuro no fundo.\n\n• Interruptor desligado: menu lateral totalmente original do navegador.\n\n• O controle deslizante de transparência do menu lateral foi removido; a janela de extensões mantém o seu.",
                "Samsung Pass e preenchimento automático",
                "• Mais uma tentativa de silenciar o spam em segundo plano do Samsung Pass para quem o usa como gerenciador padrão: o bloqueio agora atua na barra de endereços e na janela de pesquisa.\n\n• Restaurado o preenchimento confiável em sites para Bitwarden, 1Password, Proton Pass, KeePassDX e Google.",
                "",
                "",
                "De mim",
                "Este projeto é desenvolvido e mantido totalmente de graça, por conta própria e no meu tempo livre. Agradeço muito pela compreensão e paciência quando correções ou novas ideias levam um pouco mais de tempo.\n\nSe encontrar um erro ou quiser sugerir um recurso, o melhor lugar é o GitHub Issues: em redes sociais e chats há notificações demais e algo pode passar despercebido. Obrigado por usar o SBrowserX e ajudar a torná-lo melhor! 😊",
                "Entendi, obrigado",
                "↓ Role até o final",
                "",
                "",
            };
            case "de": return new String[] {
                "Neu in SBrowserX",
                "★ Seitenmenü: Zwei stabile Modi",
                "Dieses Update behält zwei stabile Modi für das Seitenmenü bei und setzt andere experimentelle Designänderungen wegen Instabilität auf einigen Geräten vorübergehend zurück.\n\n• Schalter EIN: originales halbtransparentes Seitenmenü mit Live-Unschärfe ohne dunklen Hintergrundschleier.\n\n• Schalter AUS: vollständig originales Browser-Seitenmenü.\n\n• Der Transparenz-Regler des Seitenmenüs wurde entfernt; das Erweiterungsfenster behält seinen eigenen Regler.",
                "Samsung Pass & Autofill-Stabilität",
                "• Ein weiterer Versuch, Hintergrund-Spam von Samsung Pass bei Nutzern mit Samsung Pass als Standardmanager zu unterdrücken: Die Blockierung greift gezielt in der Adressleiste und im Suchfenster.\n\n• Bewährtes Autofill-Verhalten auf Websites wiederhergestellt, sodass Bitwarden, 1Password, Proton Pass, KeePassDX und Google zuverlässig funktionieren.",
                "",
                "",
                "Von mir",
                "Dieses Projekt wird komplett kostenlos, eigenständig und in meiner Freizeit entwickelt und gepflegt. Vielen Dank für dein Verständnis und deine Geduld, wenn Fehlerbehebungen oder neue Ideen etwas mehr Zeit brauchen.\n\nWenn du einen Fehler findest oder eine Funktion vorschlagen möchtest, melde dich am besten über GitHub Issues: in sozialen Netzwerken und Chats gehen Nachrichten leicht unter. Danke, dass du SBrowserX nutzt und hilfst, es besser zu machen! 😊",
                "Verstanden, danke",
                "↓ Bis zum Ende scrollen",
                "",
                "",
            };
            case "fr": return new String[] {
                "Nouveautés dans SBrowserX",
                "★ Menu latéral : deux modes stables",
                "Cette mise à jour conserve deux modes stables pour le menu latéral et annule temporairement les autres modifications expérimentales en raison d'instabilités sur certains appareils.\n\n• Interrupteur activé : menu latéral semi-transparent d'origine avec flou en direct et sans voile sombre.\n\n• Interrupteur désactivé : menu latéral entièrement d'origine du navigateur.\n\n• Le curseur de transparence du menu latéral a été retiré ; la fenêtre des extensions garde le sien.",
                "Samsung Pass et remplissage automatique",
                "• Nouvelle tentative pour bloquer les fenêtres en arrière-plan de Samsung Pass lorsqu'il est défini par défaut : le blocage cible la barre d'adresse et la fenêtre de recherche.\n\n• Comportement fiable restauré sur les sites pour Bitwarden, 1Password, Proton Pass, KeePassDX et Google.",
                "",
                "",
                "De ma part",
                "Ce projet est développé et maintenu entièrement gratuitement, par mes propres moyens et sur mon temps libre. Je vous remercie vivement pour votre compréhension et votre patience lorsque les corrections ou nouvelles idées demandent un peu plus de temps.\n\nSi vous trouvez un bug ou souhaitez proposer une fonctionnalité, le mieux est d'écrire dans GitHub Issues : sur les réseaux sociaux et chats, les notifications sont trop nombreuses et on peut facilement rater un message. Merci d'utiliser SBrowserX et d'aider à l'améliorer ! 😊",
                "Compris, merci",
                "↓ Faites défiler jusqu'en bas",
                "",
                "",
            };
            case "it": return new String[] {
                "Novità in SBrowserX",
                "★ Menu laterale: due modalità stabili",
                "Questo aggiornamento mantiene due modalità stabili per il menu laterale e annulla temporaneamente le altre modifiche sperimentali per instabilità su alcuni dispositivi.\n\n• Interruttore attivo: menu laterale semitrasparente originale con sfocatura live e senza velo scuro.\n\n• Interruttore spento: menu laterale completamente originale del browser.\n\n• Il cursore della trasparenza del menu laterale è stato rimosso; la finestra estensioni mantiene il proprio.",
                "Samsung Pass e compilazione automatica",
                "• Nuovo tentativo di bloccare lo spam in background di Samsung Pass per chi lo usa come gestore predefinito: il blocco è ora mirato alla barra degli indirizzi e alla finestra di ricerca.\n\n• Ripristinata la compilazione automatica affidabile sui siti per Bitwarden, 1Password, Proton Pass, KeePassDX e Google.",
                "",
                "",
                "Da parte mia",
                "Questo progetto è sviluppato e mantenuto completamente gratis, da solo e nel mio tempo libero. Ti ringrazio molto per la comprensione e la pazienza se le correzioni o le nuove idee richiedono un po' più di tempo.\n\nSe trovi un errore o vuoi suggerire una funzione, il posto migliore è GitHub Issues: su social e chat arrivano troppe notifiche ed è facile perdere qualcosa. Grazie per usare SBrowserX e aiutare a migliorarlo! 😊",
                "Capito, grazie",
                "↓ Scorri fino in fondo",
                "",
                "",
            };
            case "pl": return new String[] {
                "Nowości w SBrowserX",
                "★ Menu boczne: dwa stabilne tryby",
                "Ta aktualizacja zachowuje dwa stabilne tryby menu bocznego i tymczasowo cofa pozostałe eksperymentalne zmiany z powodu niestabilności na części urządzeń.\n\n• Przełącznik WŁ.: fabryczne półprzezroczyste menu boczne z rozmyciem na żywo i bez ciemnej zasłony tła.\n\n• Przełącznik WYŁ.: całkowicie fabryczne menu boczne przeglądarki.\n\n• Suwak przezroczystości menu bocznego został usunięty; okno dodatków zachowało własny suwak.",
                "Samsung Pass i autouzupełnianie",
                "• Kolejna próba wyciszenia spamu w tle z Samsung Pass dla osób używających go jako domyślnego menedżera haseł: blokada obejmuje teraz pasek adresu i okno wyszukiwania.\n\n• Przywrócono sprawdzone autouzupełnianie na stronach dla Bitwarden, 1Password, Proton Pass, KeePassDX i Google.",
                "",
                "",
                "Ode mnie",
                "Projekt jest rozwijany i utrzymywany całkowicie za darmo, samodzielnie i w moim wolnym czasie. Będę bardzo wdzięczny za wyrozumiałość i cierpliwość, gdy poprawki lub nowe pomysły zajmują trochę więcej czasu.\n\nJeśli znajdziesz błąd lub chcesz zaproponować nową funkcję, najlepiej napisać w GitHub Issues: w mediach społecznościowych i na czatach przychodzi zbyt wiele powiadomień i łatwo coś przeoczyć. Dziękuję, że korzystasz z SBrowserX i pomagasz go ulepszać! 😊",
                "Rozumiem, dzięki",
                "↓ Przewiń do końca",
                "",
                "",
            };
            case "tr": return new String[] {
                "SBrowserX Yenilikleri",
                "★ Yan menü: iki kararlı mod",
                "Bu güncelleme yan menü için iki kararlı modu korur ve farklı cihazlardaki kararsızlık nedeniyle diğer deneysel tasarım değişikliklerini geçici olarak geri alır.\n\n• Anahtar AÇIK: arka plan karartması olmadan canlı bulanıklığa sahip yarı saydam stok yan menü.\n\n• Anahtar KAPALI: tamamen stok tarayıcı yan menüsü.\n\n• Yan menü şeffaflık kaydırıcısı kaldırıldı; eklenti penceresi kendi kaydırıcısını koruyor.",
                "Samsung Pass ve otomatik doldurma",
                "• Varsayılan parola yöneticisi olarak Samsung Pass kullananlar için arka plan spamını susturmaya yönelik yeni bir deneme: engelleme adres çubuğu ve arama penceresine odaklandı.\n\n• Bitwarden, 1Password, Proton Pass, KeePassDX ve Google için web sitelerinde güvenilir otomatik doldurma geri getirildi.",
                "",
                "",
                "Benden",
                "Bu proje tamamen ücretsiz olarak, kendi imkanlarımla ve boş zamanlarımda geliştirilip sürdürülüyor. Düzeltmeler veya yeni fikirler biraz daha fazla zaman aldığında göstereceğiniz anlayış ve sabır için çok teşekkür ederim.\n\nBir hata bulursanız veya yeni bir özellik önermek isterseniz en iyi yer GitHub Issues: sosyal medya ve sohbetlerde çok fazla bildirim geldiği için gözden kaçabiliyor. SBrowserX kullandığınız ve gelişmesine yardımcı olduğunuz için teşekkürler! 😊",
                "Anladım, teşekkürler",
                "↓ Sona kadar kaydırın",
                "",
                "",
            };
            case "ar": return new String[] {
                "الجديد في SBrowserX",
                "★ القائمة الجانبية: وضعان مستقران",
                "يحتفظ هذا التحديث بوضعين مستقرين للقائمة الجانبية، مع التراجع مؤقتاً عن بقية التغييرات التجريبية بسبب عدم الاستقرار على بعض الأجهزة.\n\n• التبديل مفعّل: القائمة الجانبية الأصلية شبه الشفافة مع الضبابية الحية وبدون الغطاء الداكن في الخلفية.\n\n• التبديل متوقف: القائمة الجانبية الأصلية للمتصفح بالكامل.\n\n• تمت إزالة شريط التمرير الخاص بشفافية القائمة الجانبية، بينما احتفظت نافذة الإضافات بشريطها.",
                "Samsung Pass والملء التلقائي",
                "• محاولة جديدة لإيقاف إشعارات Samsung Pass المزعجة في الخلفية لمن يستخدمونه كمدير افتراضي: يتركز المنع الآن على شريط العناوين ونافذة البحث.\n\n• استعادة الملء التلقائي الموثوق على المواقع لخدمات Bitwarden و1Password وProton Pass وKeePassDX وGoogle.",
                "",
                "",
                "منّي إليكم",
                "يتم تطوير هذا المشروع وصيانته مجاناً بالكامل بجهدي الشخصي وفي وقت فراغي. أقدّر كثيراً تفهمكم وصبركم إذا استغرقت الإصلاحات أو الأفكار الجديدة وقتاً أطول قليلاً.\n\nإذا وجدت خطأ أو أردت اقتراح ميزة جديدة، فمن الأفضل الكتابة في GitHub Issues لأن كثرة الإشعارات في الشبكات الاجتماعية والدردشات تجعل من السهل تفويت الرسائل. شكراً لاستخدامكم SBrowserX ومساهمتكم في تحسينه! 😊",
                "فهمت، شكراً",
                "↓ مرر حتى النهاية",
                "",
                "",
            };
            case "fa": return new String[] {
                "تغییرات جدید SBrowserX",
                "★ منوی کناری: دو حالت پایدار",
                "این به‌روزرسانی دو حالت پایدار را برای منوی کناری نگه می‌دارد و سایر تغییرات آزمایشی را به‌طور موقت به دلیل ناپایداری در برخی دستگاه‌ها برمی‌گرداند.\n\n• کلید روشن: منوی کناری نیمه‌شفاف اصلی با تاری زنده و بدون لایه تیره پس‌زمینه.\n\n• کلید خاموش: منوی کناری کاملاً اصلی مرورگر.\n\n• نوار لغزنده شفافیت منوی کناری حذف شد؛ پنجره افزونه‌ها نوار لغزنده خود را حفظ کرده است.",
                "Samsung Pass و تکمیل خودکار",
                "• تلاش جدید برای جلوگیری از مزاحمت‌های پس‌زمینه Samsung Pass برای کاربرانی که آن را به‌عنوان مدیر پیش‌فرض انتخاب کرده‌اند: مسدودسازی روی نوار آدرس و پنجره جستجو متمرکز شد.\n\n• عملکرد پایدار تکمیل خودکار در وب‌سایت‌ها برای Bitwarden، 1Password، Proton Pass، KeePassDX و Google بازگردانده شد.",
                "",
                "",
                "از طرف من",
                "این پروژه کاملاً رایگان، به‌صورت مستقل و در اوقات فراغت من توسعه و پشتیبانی می‌شود. از درک و صبوری شما در زمانی که رفع خطاها یا ایده‌های جدید کمی بیشتر طول می‌کشد بسیار سپاسگزارم.\n\nاگر خطایی پیدا کردید یا پیشنهادی دارید، بهترین جا GitHub Issues است چون در شبکه‌های اجتماعی و چت‌ها اعلان‌ها زیاد است و ممکن است پیامی جا بماند. ممنون که از SBrowserX استفاده می‌کنید و به بهتر شدنش کمک می‌کنید! 😊",
                "متوجه شدم، ممنون",
                "↓ تا پایین پیمایش کنید",
                "",
                "",
            };
            case "hi": return new String[] {
                "SBrowserX में नया क्या है",
                "★ साइड मेनू: दो स्थिर मोड",
                "यह अपडेट साइड मेनू के लिए दो स्थिर मोड रखता है और विभिन्न डिवाइसों पर अस्थिरता के कारण अन्य प्रयोगात्मक बदलावों को अस्थायी रूप से वापस लेता है।\n\n• टॉगल चालू: बिना डार्क बैकग्राउंड परत के लाइव ब्लर वाला स्टॉक अर्ध-पारदर्शी साइड मेनू।\n\n• टॉगल बंद: पूरी तरह से स्टॉक ब्राउज़र साइड मेनू।\n\n• साइड मेनू पारदर्शिता स्लाइडर हटा दिया गया है; एक्सटेंशन पॉपअप में अपना स्लाइडर बना हुआ है।",
                "Samsung Pass और ऑटोफिल स्थिरता",
                "• डिफ़ॉल्ट पासवर्ड मैनेजर के रूप में Samsung Pass का उपयोग करने वालों के लिए बैकग्राउंड स्पैम रोकने का एक और प्रयास: अवरोधन अब एड्रेस बार और सर्च विंडो पर केंद्रित है।\n\n• वेबसाइटों पर Bitwarden, 1Password, Proton Pass, KeePassDX और Google के लिए विश्वसनीय ऑटोफिल बहाल किया गया।",
                "",
                "",
                "मेरी ओर से",
                "यह प्रोजेक्ट पूरी तरह मुफ़्त, मेरे अपने प्रयासों से और खाली समय में विकसित और मेंटेन किया जाता है। सुधारों या नए विचारों में थोड़ा अधिक समय लगने पर आपकी समझ और धैर्य के लिए बहुत धन्यवाद।\n\nअगर आपको कोई बग मिले या नई सुविधा का सुझाव देना हो, तो GitHub Issues सबसे बेहतर जगह है क्योंकि सोशल मीडिया और चैट में बहुत सारे नोटिफिकेशन आते हैं। SBrowserX का उपयोग करने और इसे बेहतर बनाने में मदद करने के लिए धन्यवाद! 😊",
                "समझ गया, धन्यवाद",
                "↓ नीचे तक स्क्रॉल करें",
                "",
                "",
            };
            case "zh": return new String[] {
                "SBrowserX 更新内容",
                "★ 侧边菜单：两种稳定模式",
                "本次更新为侧边菜单保留了两种稳定模式，并因部分设备上的不稳定问题暂时回退了其余实验性外观修改。\n\n• 开关开启：原生半透明侧边菜单，带实时模糊且无背景暗色遮罩。\n\n• 开关关闭：完全原生的浏览器侧边菜单。\n\n• 已移除侧边菜单透明度滑块，扩展弹窗仍保留各自的透明度滑块。",
                "Samsung Pass 与自动填充稳定性",
                "• 再次尝试屏蔽将 Samsung Pass 设为默认密码管理器时的后台弹窗干扰：拦截范围已限定在地址栏与搜索弹窗。\n\n• 恢复可靠的网页自动填充逻辑，Bitwarden、1Password、Proton Pass、KeePassDX 和 Google 可稳定提示密码。",
                "",
                "",
                "开发者寄语",
                "本项目完全免费，由我在业余时间独立开发和维护。如果修复问题或实现新想法需要多一点时间，非常感谢你的理解与耐心。\n\n如果你发现了问题或想提出新功能建议，最好在 GitHub Issues 中反馈：社交平台和群聊通知太多，很容易遗漏。感谢你使用 SBrowserX 并帮助它变得更好！😊",
                "明白了，谢谢",
                "↓ 向下滚动到底部",
                "",
                "",
            };
            case "ja": return new String[] {
                "SBrowserX の新機能",
                "★ サイドメニュー：2つの安定モード",
                "今回のアップデートではサイドメニューに2つの安定モードのみを残し、端末ごとの不安定さを避けるためその他の実験的な変更を一時的に元に戻しました。\n\n• トグルON：背景の暗いベールなしのライブぼかし付き純正半透明サイドメニュー。\n\n• トグルOFF：完全な純正ブラウザのサイドメニュー。\n\n• サイドメニューの透明度スライダーは削除され、拡張機能ポップアップのスライダーのみ残っています。",
                "Samsung Pass と自動入力の安定性",
                "• Samsung Pass をデフォルトのパスワードマネージャーに設定している場合のバックグラウンド通知スパムを抑える新たな対策を適用し、アドレスバーと検索ウィンドウを対象にしました。\n\n• Bitwarden、1Password、Proton Pass、KeePassDX、Google がウェブサイトで安定して自動入力を提案するよう復元しました。",
                "",
                "",
                "開発者より",
                "このプロジェクトは完全に無料で、自分の空き時間に一人で開発・維持しています。修正や新しいアイデアの実装に少し時間がかかることもありますが、ご理解とご協力に感謝します。\n\nバグを見つけた場合や新機能の提案は、GitHub Issues にお願いします。SNSやチャットは通知が多く見落としやすいためです。SBrowserX をご利用いただきありがとうございます！😊",
                "了解しました",
                "↓ 最後までスクロールしてください",
                "",
                "",
            };
            case "ko": return new String[] {
                "SBrowserX 새로운 기능",
                "★ 사이드 메뉴: 두 가지 안정 모드",
                "이번 업데이트에서는 사이드 메뉴에 두 가지 안정 모드만 유지하고, 기기별 불안정성으로 인해 나머지 실험적 스타일 변경은 일시적으로 되돌렸습니다.\n\n• 토글 ON: 어두운 배경 가림막 없이 라이브 블러가 적용된 순정 반투명 사이드 메뉴.\n\n• 토글 OFF: 완전한 순정 브라우저 사이드 메뉴.\n\n• 사이드 메뉴 투명도 슬라이더는 제거되었으며, 확장 프로그램 팝업은 자체 슬라이더를 유지합니다.",
                "Samsung Pass 및 자동 완성 안정성",
                "• Samsung Pass를 기본 비밀번호 관리자로 사용하는 환경에서 백그라운드 스팸 팝업을 막기 위한 추가 시도를 적용해 주소창과 검색 창을 대상으로 차단합니다.\n\n• Bitwarden, 1Password, Proton Pass, KeePassDX, Google이 웹사이트에서 안정적으로 비밀번호 입력을 제안하도록 복원했습니다.",
                "",
                "",
                "개발자 한마디",
                "이 프로젝트는 완전히 무료로, 제가 여가 시간에 혼자 개발하고 유지하고 있습니다. 오류 수정이나 새로운 아이디어 구현에 시간이 조금 더 걸릴 때 이해해 주시고 기다려 주셔서 감사합니다.\n\n오류를 발견하거나 새 기능을 제안하고 싶다면 GitHub Issues에 남겨 주세요. SNS나 채팅은 알림이 너무 많아 놓치기 쉽습니다. SBrowserX를 사용해 주셔서 감사합니다! 😊",
                "확인했습니다",
                "↓ 끝까지 스크롤하세요",
                "",
                "",
            };
            case "id": return new String[] {
                "Yang Baru di SBrowserX",
                "★ Menu samping: dua mode stabil",
                "Pembaruan ini mempertahankan dua mode stabil untuk menu samping dan mengembalikan sementara perubahan eksperimental lainnya karena ketidakstabilan di beberapa perangkat.\n\n• Sakelar AKTIF: menu samping semitransparan bawaan dengan blur langsung tanpa lapisan gelap di latar.\n\n• Sakelar NONAKTIF: menu samping browser sepenuhnya bawaan.\n\n• Penggeser transparansi menu samping telah dihapus; popup ekstensi tetap memiliki penggesernya sendiri.",
                "Samsung Pass & stabilitas isi otomatis",
                "• Upaya lanjutan untuk meredam spam latar belakang Samsung Pass bagi pengguna yang menjadikannya pengelola sandi default: pemblokiran difokuskan pada bilah alamat dan jendela pencarian.\n\n• Memulihkan isi otomatis situs web yang stabil untuk Bitwarden, 1Password, Proton Pass, KeePassDX, dan Google.",
                "",
                "",
                "Dari saya",
                "Proyek ini dikembangkan dan dipelihara sepenuhnya gratis secara mandiri di waktu luang saya. Terima kasih banyak atas pengertian dan kesabaran jika perbaikan atau ide baru membutuhkan sedikit lebih banyak waktu.\n\nJika kamu menemukan bug atau ingin menyarankan fitur baru, tempat terbaik adalah GitHub Issues karena notifikasi di media sosial dan chat terlalu banyak sehingga mudah terlewat. Terima kasih sudah menggunakan SBrowserX! 😊",
                "Mengerti, terima kasih",
                "↓ Gulir sampai bawah",
                "",
                "",
            };
            case "vi": return new String[] {
                "Có gì mới trong SBrowserX",
                "★ Menu bên: hai chế độ ổn định",
                "Bản cập nhật này giữ lại hai chế độ ổn định cho menu bên và tạm thời hoàn tác các thay đổi thử nghiệm khác do thiếu ổn định trên một số thiết bị.\n\n• Bật công tắc: menu bên bán trong suốt mặc định với làm mờ trực tiếp và không có lớp phủ tối nền.\n\n• Tắt công tắc: menu bên hoàn toàn mặc định của trình duyệt.\n\n• Thanh trượt độ trong suốt menu bên đã được gỡ bỏ; cửa sổ tiện ích vẫn giữ thanh trượt riêng.",
                "Samsung Pass & độ ổn định tự điền",
                "• Thử nghiệm thêm một giải pháp chặn thông báo nền của Samsung Pass cho người dùng đặt làm trình quản lý mật khẩu mặc định: việc chặn tập trung vào thanh địa chỉ và cửa sổ tìm kiếm.\n\n• Khôi phục tính năng tự điền ổn định trên trang web cho Bitwarden, 1Password, Proton Pass, KeePassDX và Google.",
                "",
                "",
                "Từ mình",
                "Dự án này được mình phát triển và duy trì hoàn toàn miễn phí trong thời gian rảnh. Rất cảm ơn sự thông cảm và kiên nhẫn của bạn nếu việc sửa lỗi hoặc thêm tính năng mới mất thêm chút thời gian.\n\nNếu bạn phát hiện lỗi hoặc muốn đề xuất tính năng, nơi tốt nhất là GitHub Issues vì mạng xã hội và nhóm chat có quá nhiều thông báo nên rất dễ bị sót. Cảm ơn bạn đã sử dụng SBrowserX! 😊",
                "Đã hiểu, cảm ơn",
                "↓ Cuộn xuống cuối",
                "",
                "",
            };
            case "nl": return new String[] {
                "Nieuw in SBrowserX",
                "★ Zijmenu: twee stabiele modi",
                "Deze update behoudt twee stabiele modi voor het zijmenu en draait andere experimentele wijzigingen tijdelijk terug vanwege instabiliteit op sommige apparaten.\n\n• Schakelaar AAN: standaard semitransparant zijmenu met live vervaging zonder donkere achtergrondwaas.\n\n• Schakelaar UIT: volledig standaard zijmenu van de browser.\n\n• De transparantieschuifregelaar voor het zijmenu is verwijderd; het extensievenster behoudt zijn eigen schuifregelaar.",
                "Samsung Pass & automatisch invullen",
                "• Nieuwe poging om achtergrondspam van Samsung Pass te dempen voor gebruikers die dit als standaard wachtwoordbeheerder hebben ingesteld: de blokkering richt zich nu op de adresbalk en het zoekvenster.\n\n• Betrouwbaar automatisch invullen op websites hersteld voor Bitwarden, 1Password, Proton Pass, KeePassDX en Google.",
                "",
                "",
                "Van mij",
                "Dit project wordt volledig gratis, zelfstandig en in mijn vrije tijd ontwikkeld en onderhouden. Heel erg bedankt voor je begrip en geduld wanneer oplossingen of nieuwe ideeën iets meer tijd kosten.\n\nAls je een fout vindt of een functie wilt voorstellen, kun je dat het beste melden via GitHub Issues: op sociale media en in chats komen te veel meldingen binnen waardoor iets makkelijk gemist wordt. Bedankt dat je SBrowserX gebruikt! 😊",
                "Begrepen, bedankt",
                "↓ Scroll helemaal naar beneden",
                "",
                "",
            };
            case "sw": return new String[] {
                "Vipya katika SBrowserX",
                "★ Menyu ya pembeni: njia mbili thabiti",
                "Sasisho hili linabakiza njia mbili thabiti za menyu ya pembeni na kurudisha nyuma kwa muda mabadiliko mengine ya majaribio kutokana na kutokuwa thabiti kwenye baadhi ya vifaa.\n\n• Swichi IMEWASHWA: menyu asili ya pembeni yenye uwazi na ukungu wa moja kwa moja bila pazia jeusi nyuma.\n\n• Swichi IMEZIMWA: menyu asili kabisa ya kivinjari.\n\n• Kitelezi cha uwazi wa menyu ya pembeni kimeondolewa; dirisha la viendelezi limebakiza kitelezi chake.",
                "Samsung Pass na ujazaji kiotomatiki",
                "• Jaribio jingine la kuzuia usumbufu wa chinichini wa Samsung Pass kwa wanaotumia kama kidhibiti chaguomsingi: kizuizi kinalenga upau wa anwani na dirisha la utafutaji.\n\n• Ujazaji thabiti wa tovuti umerejeshwa kwa Bitwarden, 1Password, Proton Pass, KeePassDX, na Google.",
                "",
                "",
                "Kutoka kwangu",
                "Mradi huu unatengenezwa na kudumishwa bure kabisa kwa juhudi zangu binafsi wakati wa mapumziko. Nashukuru sana kwa uelewa na uvumilivu wako ikiwa marekebisho au mawazo mapya yatachukua muda kidogo zaidi.\n\nUkipata hitilafu au unataka kupendekeza kipengele kipya, mahali bora zaidi ni GitHub Issues kwa sababu arifa za mitandao ya kijamii ni nyingi sana. Asante kwa kutumia SBrowserX! 😊",
                "Nimeelewa, asante",
                "↓ Sogeza hadi mwisho",
                "",
                "",
            };
            default: return new String[] {
                "What's New in SBrowserX",
                "★ Side Menu: Two Stable Modes",
                "This update keeps two stable modes for the Side Menu, while all other experimental Side Menu styling changes have been temporarily rolled back due to instability across different devices.\n\n• Toggle ON: stock semi-transparent Side Menu with live blur and without the dark background dim veil.\n\n• Toggle OFF: completely stock browser Side Menu.\n\n• The Side Menu transparency slider has been removed to avoid corner and frame glitches on some devices. The Extensions Popup keeps its own transparency slider.",
                "Samsung Pass & Autofill Stability",
                "• Another attempt to silence background Samsung Pass spam for users who have Samsung Pass set as their default password manager: blocking is now scoped directly to the address bar and the search window popup.\n\n• Restored proven webpage autofill behavior so Bitwarden, 1Password, Proton Pass, KeePassDX, and Google Password Manager reliably offer password prompts on websites.",
                "",
                "",
                "From me",
                "This project is developed and maintained completely free of charge, on my own and in my spare time. I truly appreciate your understanding and patience when fixes or new ideas take a little longer.\n\nIf you find a bug or want to suggest a feature, the best place to reach me is GitHub Issues: social media and chat groups generate too many notifications, making it easy to miss messages. Thank you for using SBrowserX and helping make it better! 😊",
                "Got it, thanks",
                "↓ Scroll to the bottom",
                "",
                "",
            };
        }
    }

    public static String[] getWelcome(String lang) {
        if (lang == null) lang = "en";
        switch (lang) {
            case "ru": return new String[] {
                "Добро пожаловать в SBrowserX",
                "★ С чего начать",
                "Всё управление модом собрано в «Настройки → SBrowserX». Загляните туда, чтобы в пару кликов поставить расширения, настроить стартовую страницу, оформление, приватность и резервное копирование.",
                "Что уже доступно",
                "• Расширения Chrome: установка из Chrome Web Store, файлов .crx/.zip или из готового набора (uBlock Origin Lite, Bitwarden, SponsorBlock и др.).\n"
                + "• Переводчик и ИИ-сводка: 5 движков перевода (Bing, Google, Яндекс, DeepL, Gemini AI) и быстрая сводка страниц в «Ассистенте по просмотру».\n"
                + "• Внешний вид и стартовая страница: настраиваемые ярлыки, обои, погода, AMOLED-тема и «живой» блюр панелей One UI.\n"
                + "• Приватность и свобода: защита от утечек WebRTC/Fingerprint, Секретный режим с биометрией и поддержка сторонних менеджеров паролей.",
                "Совет: подключите Gemini API",
                "Откройте «Настройки → Ассистент по просмотру», создайте бесплатный ключ Gemini API в Google AI Studio и вставьте его в поле ключа - это сразу включит ИИ-сводку страниц и самый точный контекстный перевод.",
                "",
                "",
                "Понятно, поехали!",
                "↓ Пролистайте список до конца"
            };
            case "uk": return new String[] {
                "Ласкаво просимо до SBrowserX",
                "★ З чого почати",
                "Усе керування модом зібрано в «Налаштування → SBrowserX». Зазирніть туди, щоб у кілька кліків встановити розширення, налаштувати стартову сторінку, вигляд, приватність і резервне копіювання.",
                "Що вже доступно",
                "• Розширення Chrome: встановлення з Chrome Web Store, файлів .crx/.zip або готового набору (uBlock Origin Lite, Bitwarden, SponsorBlock тощо).\n"
                + "• Перекладач і ШІ-зведення: 5 рушіїв перекладу (Bing, Google, Яндекс, DeepL, Gemini AI) та швидке зведення сторінок в «Асистенті перегляду».\n"
                + "• Вигляд і стартова сторінка: ярлики, шпалери, погода, AMOLED-тема та «живий» блюр панелей One UI.\n"
                + "• Приватність і свобода: захист від витоків WebRTC/Fingerprint, Секретний режим із біометрією та підтримка сторонніх менеджерів паролів.",
                "Порада: підключіть Gemini API",
                "Відкрийте «Налаштування → Асистент перегляду», створіть безкоштовний ключ Gemini API в Google AI Studio та вставте його - це одразу ввімкне ШІ-зведення сторінок і найточніший контекстний переклад.",
                "",
                "",
                "Зрозуміло, поїхали!",
                "↓ Прогорніть список до кінця"
            };
            case "es": return new String[] {
                "Bienvenido a SBrowserX",
                "★ Por dónde empezar",
                "Todos los ajustes del mod están en «Ajustes → SBrowserX». Ábrelo para instalar extensiones, personalizar la página de inicio, la apariencia, la privacidad y las copias de seguridad.",
                "Qué incluye",
                "• Extensiones de Chrome: instala desde Chrome Web Store, archivos .crx/.zip o el paquete recomendado (uBlock Origin Lite, Bitwarden, SponsorBlock, etc.).\n"
                + "• Traductor y Resumen IA: 5 motores de traducción (Bing, Google, Yandex, DeepL, Gemini AI) y resumen instantáneo en «Asistente de navegación».\n"
                + "• Diseño y Página de inicio: accesos directos, fondos, clima, tema AMOLED y desenfoque vivo de One UI.\n"
                + "• Privacidad y libertad: protección WebRTC/Fingerprint, Modo Secreto con biometría y gestores de contraseñas de terceros.",
                "Consejo: conecta Gemini API",
                "Abre «Ajustes → Asistente de navegación» y pega una clave gratuita de Gemini API de Google AI Studio para activar el resumen IA y la traducción más precisa.",
                "",
                "",
                "¡Entendido, vamos!",
                "↓ Desplázate hasta el final"
            };
            case "pt": return new String[] {
                "Bem-vindo ao SBrowserX",
                "★ Por onde começar",
                "Todos os controles do mod ficam em «Configurações → SBrowserX». Abra lá para instalar extensões, personalizar a página inicial, visual, privacidade e backup.",
                "O que já está disponível",
                "• Extensões do Chrome: instale pela Chrome Web Store, arquivos .crx/.zip ou pelo pacote recomendado (uBlock Origin Lite, Bitwarden, SponsorBlock, etc.).\n"
                + "• Tradutor e Resumo IA: 5 motores (Bing, Google, Yandex, DeepL, Gemini AI) e resumo rápido no «Assistente de navegação».\n"
                + "• Visual e Página Inicial: atalhos, papéis de parede, clima, tema AMOLED e desfoque ao vivo da One UI.\n"
                + "• Privacidade e liberdade: proteção WebRTC/Fingerprint, Modo Secreto com biometria e gerenciadores de senhas de terceiros.",
                "Dica: conecte a Gemini API",
                "Abra «Configurações → Assistente de navegação» e cole uma chave gratuita da Gemini API do Google AI Studio para ativar resumos com IA e tradução contextual.",
                "",
                "",
                "Entendi, vamos lá!",
                "↓ Role até o final"
            };
            case "de": return new String[] {
                "Willkommen bei SBrowserX",
                "★ Erste Schritte",
                "Alle Mod-Optionen findest du unter «Einstellungen → SBrowserX». Dort kannst du Erweiterungen installieren sowie Startseite, Design, Datenschutz und Backups einrichten.",
                "Das ist bereits dabei",
                "• Chrome-Erweiterungen: Installation aus dem Chrome Web Store, aus .crx/.zip-Dateien oder dem empfohlenen Paket (uBlock Origin Lite, Bitwarden, SponsorBlock usw.).\n"
                + "• Übersetzer & KI-Zusammenfassung: 5 Engines (Bing, Google, Yandex, DeepL, Gemini AI) plus Seitenzusammenfassung im «Browsing-Assistent».\n"
                + "• Design & Startseite: anpassbare Verknüpfungen, Hintergrundbilder, Wetter, AMOLED-Theme und Live-Blur im One-UI-Stil.\n"
                + "• Datenschutz & Freiheit: WebRTC-/Fingerprint-Schutz, Geheimer Modus mit Biometrie und Drittanbieter-Passwortmanager.",
                "Tipp: Gemini API verbinden",
                "Öffne «Einstellungen → Browsing-Assistent» und füge einen kostenlosen Gemini-API-Key aus Google AI Studio ein - für KI-Zusammenfassungen und präzise Übersetzungen.",
                "",
                "",
                "Verstanden, los geht's!",
                "↓ Bis zum Ende scrollen"
            };
            case "fr": return new String[] {
                "Bienvenue dans SBrowserX",
                "★ Pour bien démarrer",
                "Tous les réglages du mod sont regroupés dans « Paramètres → SBrowserX » : extensions, page de démarrage, apparence, confidentialité et sauvegarde.",
                "Ce qui est déjà inclus",
                "• Extensions Chrome : installez depuis le Chrome Web Store, des fichiers .crx/.zip ou le pack recommandé (uBlock Origin Lite, Bitwarden, SponsorBlock, etc.).\n"
                + "• Traducteur et Résumé IA : 5 moteurs (Bing, Google, Yandex, DeepL, Gemini AI) et résumé instantané dans « Assistant de navigation ».\n"
                + "• Design et Page de démarrage : raccourcis, fonds d'écran, météo, thème AMOLED et flou dynamique One UI.\n"
                + "• Confidentialité et liberté : protection WebRTC/Fingerprint, Mode Secret biométrique et gestionnaires de mots de passe tiers.",
                "Astuce : connectez Gemini API",
                "Ouvrez « Paramètres → Assistant de navigation » et collez une clé gratuite Gemini API (Google AI Studio) pour activer les résumés IA et la traduction contextuelle.",
                "",
                "",
                "Compris, c'est parti !",
                "↓ Faites défiler jusqu'en bas"
            };
            case "it": return new String[] {
                "Benvenuto in SBrowserX",
                "★ Da dove iniziare",
                "Tutte le opzioni della mod sono in «Impostazioni → SBrowserX»: installa estensioni e personalizza pagina iniziale, aspetto, privacy e backup.",
                "Cosa è già disponibile",
                "• Estensioni Chrome: dal Chrome Web Store, da file .crx/.zip o dal pacchetto consigliato (uBlock Origin Lite, Bitwarden, SponsorBlock, ecc.).\n"
                + "• Traduttore e Riepilogo IA: 5 motori (Bing, Google, Yandex, DeepL, Gemini AI) e riepilogo rapido nell'«Assistente navigazione».\n"
                + "• Aspetto e Pagina iniziale: scorciatoie, sfondi, meteo, tema AMOLED e sfocatura live One UI.\n"
                + "• Privacy e libertà: protezione WebRTC/Fingerprint, Modalità Segreta con biometria e gestori di password di terze parti.",
                "Consiglio: collega Gemini API",
                "Apri «Impostazioni → Assistente navigazione» e inserisci una chiave gratuita Gemini API di Google AI Studio per attivare i riepiloghi IA e la traduzione contestuale.",
                "",
                "",
                "Capito, iniziamo!",
                "↓ Scorri fino in fondo"
            };
            case "pl": return new String[] {
                "Witaj w SBrowserX",
                "★ Od czego zacząć",
                "Wszystkie ustawienia moda znajdziesz w «Ustawienia → SBrowserX» - zainstalujesz tam rozszerzenia, ustawisz stronę startową, wygląd, prywatność i kopie zapasowe.",
                "Co jest już dostępne",
                "• Rozszerzenia Chrome: z Chrome Web Store, plików .crx/.zip lub gotowego pakietu (uBlock Origin Lite, Bitwarden, SponsorBlock itp.).\n"
                + "• Tłumacz i Podsumowanie AI: 5 silników (Bing, Google, Yandex, DeepL, Gemini AI) oraz szybkie podsumowania w «Asystencie przeglądania».\n"
                + "• Wygląd i Strona startowa: skróty, tapety, pogoda, motyw AMOLED i żywy blur pasków One UI.\n"
                + "• Prywatność i swoboda: ochrona WebRTC/Fingerprint, Tryb Tajny z biometrią oraz zewnętrzne menedżery haseł.",
                "Wskazówka: podłącz Gemini API",
                "Otwórz «Ustawienia → Asystent przeglądania» i wklej darmowy klucz Gemini API z Google AI Studio - włączy to podsumowania AI i najdokładniejsze tłumaczenie.",
                "",
                "",
                "Jasne, zaczynajmy!",
                "↓ Przewiń do końca"
            };
            case "tr": return new String[] {
                "SBrowserX'e Hoş Geldiniz",
                "★ Nereden Başlamalı",
                "Tüm mod ayarları «Ayarlar → SBrowserX» altındadır. Eklentileri kurmak, başlangıç sayfasını, görünümü, gizliliği ve yedeklemeyi ayarlamak için oraya göz atın.",
                "Neler Sunuyor",
                "• Chrome Eklentileri: Chrome Web Mağazası'ndan, .crx/.zip dosyalarından veya önerilen paketten kurulum (uBlock Origin Lite, Bitwarden, SponsorBlock vb.).\n"
                + "• Çevirmen ve Yapay Zeka Özeti: 5 çeviri motoru (Bing, Google, Yandex, DeepL, Gemini AI) ve «Tarama asistanı» ile hızlı sayfa özeti.\n"
                + "• Görünüm ve Başlangıç Sayfası: kısayollar, duvar kağıtları, hava durumu, AMOLED tema ve canlı One UI bulanıklığı.\n"
                + "• Gizlilik ve Özgürlük: WebRTC/Fingerprint koruması, biyometrik Gizli Mod ve üçüncü taraf şifre yöneticileri.",
                "İpucu: Gemini API Bağlayın",
                "«Ayarlar → Tarama asistanı» bölümüne Google AI Studio'dan ücretsiz Gemini API anahtarı ekleyerek yapay zeka özetlerini ve en doğru çeviriyi açın.",
                "",
                "",
                "Anladım, başlayalım!",
                "↓ Listenin sonuna kaydırın"
            };
            case "ar": return new String[] {
                "مرحباً بك في SBrowserX",
                "★ من أين تبدأ",
                "تجد جميع إعدادات التعديل في «الإعدادات ← SBrowserX» لتثبيت الإضافات وتخصيص صفحة البداية والمظهر والخصوصية والنسخ الاحتياطي.",
                "ما المتوفر حالياً",
                "• إضافات Chrome: التثبيت من سوق Chrome أو ملفات .crx/.zip أو الحزمة المقترحة (uBlock Origin Lite وBitwarden وSponsorBlock وغيرها).\n"
                + "• المترجم وملخص الذكاء الاصطناعي: 5 محركات ترجمة (Bing وGoogle وYandex وDeepL وGemini AI) وملخص فوري في «مساعد التصفح».\n"
                + "• المظهر وصفحة البداية: اختصارات وخلفيات وطقس ووضع AMOLED وتضبيب One UI الحي.\n"
                + "• الخصوصية والحرية: حماية WebRTC/Fingerprint والوضع السري بالبصمة ودعم مديري كلمات المرور الخارجيين.",
                "نصيحة: اربط Gemini API",
                "افتح «الإعدادات ← مساعد التصفح» وأضف مفتاح Gemini API مجانياً من Google AI Studio لتفعيل ملخصات الذكاء الاصطناعي وأدق ترجمة سياقية.",
                "",
                "",
                "فهمت، لنبدأ!",
                "↓ مرر إلى الأسفل للمتابعة"
            };
            case "fa": return new String[] {
                "به SBrowserX خوش آمدید",
                "★ از کجا شروع کنیم",
                "همه تنظیمات مود در «تنظیمات ← SBrowserX» قرار دارد؛ از آنجا می‌توانید افزونه نصب کنید و صفحه شروع، ظاهر، حریم خصوصی و پشتیبان‌گیری را تنظیم کنید.",
                "امکانات آماده استفاده",
                "• افزونه‌های کروم: نصب از Chrome Web Store، فایل‌های .crx/.zip یا بسته پیشنهادی (uBlock Origin Lite، Bitwarden، SponsorBlock و غیره).\n"
                + "• مترجم و خلاصه هوش مصنوعی: ۵ موتور ترجمه (Bing، Google، Yandex، DeepL، Gemini AI) و خلاصه‌سازی صفحات در «دستیار مرور».\n"
                + "• ظاهر و صفحه شروع: میانبرها، پس‌زمینه، آب‌وهوا، تم AMOLED و محوشدگی زنده One UI.\n"
                + "• حریم خصوصی و آزادی: محافظت WebRTC/Fingerprint، حالت محرمانه با بیومتریک و پشتیبانی از مدیران رمز عبور.",
                "نکته: اتصال Gemini API",
                "در «تنظیمات ← دستیار مرور» یک کلید رایگان Gemini API از Google AI Studio وارد کنید تا خلاصه هوش مصنوعی و دقیق‌ترین ترجمه فعال شود.",
                "",
                "",
                "متوجه شدم، بزن بریم!",
                "↓ تا انتها اسکرول کنید"
            };
            case "hi": return new String[] {
                "SBrowserX में आपका स्वागत है",
                "★ शुरुआत कहाँ से करें",
                "मॉड की सभी सेटिंग्स «सेटिंग्स → SBrowserX» में हैं - वहाँ से एक्सटेंशन इंस्टॉल करें और स्टार्ट पेज, थीम, प्राइवेसी व बैकअप सेट करें।",
                "पहले से क्या उपलब्ध है",
                "• Chrome एक्सटेंशन: Chrome Web Store, .crx/.zip फ़ाइलों या सुझाए गए पैक से इंस्टॉल करें (uBlock Origin Lite, Bitwarden, SponsorBlock आदि)।\n"
                + "• ट्रांसलेटर और AI सारांश: 5 अनुवाद इंजन (Bing, Google, Yandex, DeepL, Gemini AI) और «ब्राउज़िंग असिस्ट» में तेज़ पेज सारांश।\n"
                + "• लुक और स्टार्ट पेज: कस्टम शॉर्टकट, वॉलपेपर, मौसम, AMOLED थीम और लाइव One UI ब्लर।\n"
                + "• प्राइवेसी और आज़ादी: WebRTC/Fingerprint सुरक्षा, बायोमेट्रिक सीक्रेट मोड और थर्ड-पार्टी पासवर्ड मैनेजर सपोर्ट।",
                "सुझाव: Gemini API जोड़ें",
                "«सेटिंग्स → ब्राउज़िंग असिस्ट» में Google AI Studio से मुफ़्त Gemini API कुंजी जोड़ें - इससे AI सारांश और सबसे सटीक अनुवाद चालू हो जाएगा।",
                "",
                "",
                "समझ गया, शुरू करें!",
                "↓ नीचे तक स्क्रॉल करें"
            };
            case "zh": return new String[] {
                "欢迎使用 SBrowserX",
                "★ 快速上手",
                "所有增强设置均集中在「设置 → SBrowserX」中，可一键安装扩展、定制起始页、外观、隐私保护及备份恢复。",
                "核心功能一览",
                "• Chrome 扩展：支持从 Chrome 网上应用店、.crx/.zip 文件或推荐套装安装（uBlock Origin Lite、Bitwarden、SponsorBlock 等）。\n"
                + "• 智能翻译与 AI 摘要：内置 5 大翻译引擎（Bing、Google、Yandex、DeepL、Gemini AI）及「浏览助手」网页摘要。\n"
                + "• 外观与起始页：自定义快捷方式、壁纸、天气、AMOLED 纯黑主题与 One UI 实时毛玻璃模糊。\n"
                + "• 隐私与自由：WebRTC/指纹防护、保密模式指纹解锁与第三方密码管理器自动填充。",
                "小贴士：配置 Gemini API",
                "前往「设置 → 浏览助手」填入 Google AI Studio 免费获取的 Gemini API 密钥，即可开启 AI 网页摘要与高质量上下文翻译。",
                "",
                "",
                "明白了，开始体验！",
                "↓ 请滚动到底部"
            };
            case "ja": return new String[] {
                "SBrowserX へようこそ",
                "★ はじめに",
                "すべてのカスタム設定は「設定 → SBrowserX」にまとまっています。拡張機能の導入、スタートページ、外観、プライバシー、バックアップをすぐに調整できます。",
                "利用できる主な機能",
                "• Chrome 拡張機能：Chrome ウェブストア、.crx/.zip、おすすめパック（uBlock Origin Lite、Bitwarden、SponsorBlock 等）から導入可能。\n"
                + "• 翻訳と AI 要約：5 つの翻訳エンジン（Bing・Google・Yandex・DeepL・Gemini AI）と「ブラウジングアシスト」の AI 要約。\n"
                + "• 外観とスタートページ：ショートカット、壁紙、天気、AMOLED テーマ、One UI のライブブラー。\n"
                + "• プライバシーと自由度：WebRTC/フィンガープリント保護、生体認証シークレットモード、外部パスワードマネージャー対応。",
                "ヒント：Gemini API を設定",
                "「設定 → ブラウジングアシスト」に Google AI Studio の無料 Gemini API キーを設定すると、AI 要約と高精度な文脈翻訳が使えます。",
                "",
                "",
                "OK、始めましょう！",
                "↓ 最後までスクロールしてください"
            };
            case "ko": return new String[] {
                "SBrowserX에 오신 것을 환영합니다",
                "★ 시작하기",
                "모든 모드 설정은 «설정 → SBrowserX»에 모여 있습니다. 확장 프로그램 설치, 시작 페이지, 디자인, 개인정보 보호, 백업을 간편하게 설정해 보세요.",
                "주요 기능",
                "• Chrome 확장 프로그램: Chrome 웹 스토어, .crx/.zip 파일 또는 추천 팩(uBlock Origin Lite, Bitwarden, SponsorBlock 등)으로 설치.\n"
                + "• 번역기 및 AI 요약: 5개 번역 엔진(Bing, Google, Yandex, DeepL, Gemini AI)과 «브라우징 어시스트» AI 페이지 요약.\n"
                + "• 디자인 및 시작 페이지: 바로가기, 배경화면, 날씨, AMOLED 테마, One UI 실시간 블러.\n"
                + "• 개인정보 및 자유도: WebRTC/지문 추적 방지, 생체 인증 비밀 모드, 타사 비밀번호 관리자 지원.",
                "팁: Gemini API 연결",
                "«설정 → 브라우징 어시스트»에 Google AI Studio의 무료 Gemini API 키를 입력하면 AI 요약과 가장 정확한 문맥 번역이 활성화됩니다.",
                "",
                "",
                "알겠어요, 시작할게요!",
                "↓ 끝까지 스크롤하세요"
            };
            case "id": return new String[] {
                "Selamat Datang di SBrowserX",
                "★ Mulai dari Sini",
                "Semua pengaturan mod ada di «Pengaturan → SBrowserX». Buka di sana untuk memasang ekstensi, mengatur halaman awal, tampilan, privasi, dan cadangan.",
                "Yang Sudah Tersedia",
                "• Ekstensi Chrome: pasang dari Chrome Web Store, file .crx/.zip, atau paket rekomendasi (uBlock Origin Lite, Bitwarden, SponsorBlock, dll.).\n"
                + "• Penerjemah & Ringkasan AI: 5 mesin terjemahan (Bing, Google, Yandex, DeepL, Gemini AI) dan ringkasan cepat di «Asisten Penjelajahan».\n"
                + "• Tampilan & Halaman Awal: pintasan, wallpaper, cuaca, tema AMOLED, dan blur langsung One UI.\n"
                + "• Privasi & Kebebasan: perlindungan WebRTC/Fingerprint, Mode Rahasia biometrik, dan pengelola sandi pihak ketiga.",
                "Tips: Hubungkan Gemini API",
                "Buka «Pengaturan → Asisten Penjelajahan» dan tempel kunci Gemini API gratis dari Google AI Studio untuk mengaktifkan ringkasan AI dan terjemahan paling akurat.",
                "",
                "",
                "Paham, ayo mulai!",
                "↓ Gulir ke bagian bawah"
            };
            case "vi": return new String[] {
                "Chào mừng đến với SBrowserX",
                "★ Bắt đầu nhanh",
                "Mọi tùy chỉnh mod đều nằm tại «Cài đặt → SBrowserX». Mở mục này để cài tiện ích mở rộng, tùy biến trang bắt đầu, giao diện, quyền riêng tư và sao lưu.",
                "Tính năng nổi bật",
                "• Tiện ích Chrome: cài từ Chrome Web Store, tệp .crx/.zip hoặc bộ đề xuất (uBlock Origin Lite, Bitwarden, SponsorBlock, v.v.).\n"
                + "• Dịch thuật & Tóm tắt AI: 5 công cụ dịch (Bing, Google, Yandex, DeepL, Gemini AI) và tóm tắt nhanh trong «Trợ lý duyệt web».\n"
                + "• Giao diện & Trang bắt đầu: lối tắt, hình nền, thời tiết, giao diện AMOLED và làm mờ động One UI.\n"
                + "• Riêng tư & Tự do: chống rò rỉ WebRTC/Fingerprint, Chế độ Bí mật sinh trắc học và hỗ trợ trình quản lý mật khẩu bên thứ ba.",
                "Mẹo: Kết nối Gemini API",
                "Vào «Cài đặt → Trợ lý duyệt web» và dán khóa Gemini API miễn phí từ Google AI Studio để bật tóm tắt AI và bản dịch theo ngữ cảnh chính xác nhất.",
                "",
                "",
                "Hiểu rồi, bắt đầu thôi!",
                "↓ Cuộn xuống cuối danh sách"
            };
            case "nl": return new String[] {
                "Welkom bij SBrowserX",
                "★ Zo begin je",
                "Alle mod-instellingen staan in «Instellingen → SBrowserX». Daar installeer je extensies en pas je startpagina, uiterlijk, privacy en back-ups aan.",
                "Wat er al klaarstaat",
                "• Chrome-extensies: installeer via de Chrome Web Store, .crx/.zip-bestanden of het aanbevolen pakket (uBlock Origin Lite, Bitwarden, SponsorBlock, enz.).\n"
                + "• Vertaler & AI-samenvatting: 5 vertaalengines (Bing, Google, Yandex, DeepL, Gemini AI) plus paginasamenvatting in «Browse-assistent».\n"
                + "• Uiterlijk & Startpagina: snelkoppelingen, achtergronden, weer, AMOLED-thema en live One UI-blur.\n"
                + "• Privacy & vrijheid: WebRTC-/Fingerprint-bescherming, Geheime modus met biometrie en externe wachtwoordmanagers.",
                "Tip: koppel Gemini API",
                "Open «Instellingen → Browse-assistent» en plak een gratis Gemini API-sleutel uit Google AI Studio voor AI-samenvattingen en nauwkeurige vertalingen.",
                "",
                "",
                "Begrepen, aan de slag!",
                "↓ Scroll naar beneden"
            };
            case "sw": return new String[] {
                "Karibu kwenye SBrowserX",
                "★ Mahali pa Kuanza",
                "Mipangilio yote ya mod iko kwenye «Mipangilio → SBrowserX». Fungua hapo ili kuweka viendelezi, kurekebisha ukurasa wa mwanzo, muonekano, faragha na nakala rudufu.",
                "Vilivyopo Tayari",
                "• Viendelezi vya Chrome: sakinisha kutoka Chrome Web Store, faili za .crx/.zip au kifurushi kilichopendekezwa (uBlock Origin Lite, Bitwarden, SponsorBlock n.k.).\n"
                + "• Mtafsiri na Muhtasari wa AI: injini 5 za tafsiri (Bing, Google, Yandex, DeepL, Gemini AI) na muhtasari wa haraka kwenye «Msaidizi wa kuvinjari».\n"
                + "• Muonekano na Ukurasa wa Mwanzo: njia za mkato, picha za usuli, hali ya hewa, mandhari ya AMOLED na ukungu wa moja kwa moja wa One UI.\n"
                + "• Faragha na Uhuru: ulinzi wa WebRTC/Fingerprint, Hali ya Siri kwa alama ya vidole na meneja wa nywila wa nje.",
                "Kidokezo: Unganisha Gemini API",
                "Fungua «Mipangilio → Msaidizi wa kuvinjari» na uweke ufunguo wa bure wa Gemini API kutoka Google AI Studio ili kuwasha muhtasari wa AI na tafsiri sahihi.",
                "",
                "",
                "Nimeelewa, tuanze!",
                "↓ Sogeza hadi chini"
            };
            default: return new String[] {
                "Welcome to SBrowserX",
                "★ Where to Start",
                "All mod controls live in Settings → SBrowserX. Open it to install extensions, customize your Start Page, appearance, privacy, and backups in a few taps.",
                "What's Already Built In",
                "• Chrome Extensions: install from the Chrome Web Store, .crx/.zip files, or the curated starter pack (uBlock Origin Lite, Bitwarden, SponsorBlock, etc.).\n"
                + "• Translator & AI Summary: 5 translation engines (Bing, Google, Yandex, DeepL, Gemini AI) plus instant page summaries in Browsing Assist.\n"
                + "• Look & Start Page: custom shortcuts, wallpapers, weather, AMOLED theme, and live One UI frosted blur.\n"
                + "• Privacy & Freedom: WebRTC/Fingerprint protection, biometric Secret Mode, and third-party password manager autofill.",
                "Tip: Connect Gemini API",
                "Open Settings → Browsing Assist and paste a free Gemini API key from Google AI Studio to unlock AI page summaries and the most accurate context-aware translations.",
                "",
                "",
                "Got it, let's go!",
                "↓ Scroll to the bottom"
            };
        }
    }
}
