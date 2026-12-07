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
                "★ Новое стекло меню, чистый Samsung Pass и родная Галерея",
                "Обновлён внешний вид всплывающих меню, окончательно решена проблема с ложными окнами Samsung Pass, все тумблеры приведены к единому стилю браузера и починено восстановление расширений из бэкапа.\n\n• Два отдельных регулятора прозрачности: для бокового меню и для окна дополнений появились собственные тумблеры и ползунки (от 15% до 95%). После обновления обе опции автоматически включены и выставлены на оптимальные 50% - стекло у обоих окон теперь сбалансировано и совпадает по яркости. Подстроить плотность под свои обои можно в «Настройки SBrowserX -> Внешний вид» или в «Настройки -> Макет и меню -> Прозрачность и размытие панелей».\n\n• Убрана тёмная вуаль под боковым меню: раньше при открытии меню экран за ним сильно затемнялся, из-за чего стекло выглядело грязно-серым. Теперь фон под меню остаётся чистым и живым, а при выключении тумблера меню аккуратно становится плотной карточкой без грязного размытия.",
                "Интерфейс, Галерея и единый стиль",
                "• Окончательное решение проблемы Samsung Pass: больше не всплывают плашка «Pass Идентификаторы и пароли» над клавиатурой в адресной строке и окно «Переместить данные входа в Samsung Pass?» при обычном поиске. При этом Bitwarden, 1Password, Proton Pass, KeePassDX и Google Менеджер паролей работают как прежде.\n\n• Единые штатные тумблеры One UI везде: во всех экранах SBrowserX (хаб настроек, меню дополнений, стартовая страница, переводчик, резервное копирование и окно прозрачности) тумблеры теперь полностью совпадают со штатными переключателями браузера.\n\n• Контрастные иконки в окне дополнений: шестерёнка, крестик, булавка и три точки теперь чётко видны при любой прозрачности как в светлой, так и в тёмной теме.\n\n• Отступ вертикальной сетки стартовой страницы: верхний отступ по умолчанию увеличен до 54dp для более аккуратной посадки иконок (при необходимости меняется в «Настройки SBrowserX -> Стартовая страница»).\n\n• Выбор обоев напрямую из Галереи: нажатие «Выбрать фото» в настройках стартовой страницы теперь сразу открывает родную Галерею (а если в системе на это действие привязан проводник - автоматически переключается на системный выбор фото).",
                "Бэкап расширений и локализация",
                "• Восстановление расширений после бэкапа: локальный и Google Drive бэкапы теперь сохраняют список всех установленных расширений Chrome вместе с их состоянием (вкл/выкл и доступ в секретном режиме) и автоматически восстанавливают их после переустановки или переноса на новое устройство. Также проверено сохранение абсолютно всех новых и прежних настроек.\n\n• Полный перевод всех новых настроек на все 20 языков интерфейса.",
                "От меня",
                "Проект разрабатывается и поддерживается полностью бесплатно, своими силами и в свободное время. Буду очень благодарен за понимание и терпение, если на исправления или новые идеи уходит чуть больше времени.\n\nЕсли вы нашли ошибку или хотите предложить новую функцию, лучше всего писать в Issues на GitHub: в соцсетях и чатах приходит слишком много уведомлений, поэтому там легко что-то упустить. Спасибо, что пользуетесь SBrowserX и помогаете делать его лучше! 😊",
                "Спасибо, всё понятно",
                "↓ Пролистайте список до конца",
                "",
                "",
            };
            case "uk": return new String[] {
                "Що нового в SBrowserX",
                "★ Нове скло меню, чистий Samsung Pass і рідна Галерея",
                "Оновлено вигляд спливаючих меню, остаточно прибрано хибні вікна Samsung Pass, усі перемикачі переведено в єдиний стиль браузера та полагоджено відновлення розширень із бекапу.\n\n• Два окремі регулятори прозорості: для бокового меню та вікна доповнень з'явилися власні перемикачі й повзунки (15%-95%). Після оновлення обидві опції увімкнені за замовчуванням і виставлені на 50%, а за потреби їх легко підлаштувати в «Налаштування SBrowserX -> Зовнішній вигляд» або в «Макет і меню -> Прозорість і розмиття панелей».\n\n• Прибрано темну вуаль під боковим меню: екран за меню більше не затемнюється, скло стало чистим і збалансованим, а при вимкненні перемикача меню стає охайною щільною карткою.",
                "Інтерфейс, Галерея та єдиний стиль",
                "• Остаточне виправлення Samsung Pass: більше не з'являється плашка «Pass» в адресному рядку та запит збереження при пошуку, тоді як Bitwarden, 1Password, KeePassDX та Google працюють без змін.\n\n• Штатні перемикачі One UI у всіх екранах SBrowserX (хаб, доповнення, стартова, перекладач, бекап) - повний збіг зі штатними налаштуваннями браузера.\n\n• Контрастні іконки у вікні доповнень (шестерня, хрестик, шпилька, три крапки) у світлій і темній темах.\n\n• Верхній відступ вертикальної сітки стартової сторінки за замовчуванням збільшено до 54dp.\n\n• Вибір шпалер стартової напряму з рідної Галереї замість провідника.",
                "Бекап розширень і локалізація",
                "• Відновлення розширень із бекапу: локальний і Google Drive бекап тепер зберігають встановлені розширення Chrome разом із їхнім станом та автоматично відновлюють їх після перевстановлення. Перевірено збереження всіх налаштувань та додано повний переклад на всі 20 мов.",
                "Від мене",
                "Проєкт розробляється та підтримується повністю безкоштовно, власними силами й у вільний час. Буду дуже вдячний за розуміння і терпіння, якщо на виправлення чи нові ідеї йде трохи більше часу.\n\nЯкщо ви знайшли помилку або хочете запропонувати нову функцію, найкраще писати в Issues на GitHub: у соцмережах і чатах занадто багато сповіщень, тому там легко щось пропустити. Дякую, що користуєтеся SBrowserX і допомагаєте робити його кращим! 😊",
                "Дякую, все зрозуміло",
                "↓ Прогорніть список до кінця",
                "",
                "",
            };
            case "es": return new String[] {
                "Novedades en SBrowserX",
                "★ Cristal de menús, solución definitiva a Samsung Pass y Galería",
                "• Dos controles independientes de transparencia para el menú lateral y la ventana de complementos (15%-95%), activados por defecto al 50% y calibrados para coincidir entre sí. Disponibles en Ajustes de SBrowserX -> Apariencia y en Diseño y menú -> Transparencia.\n\n• Eliminado el velo oscuro detrás del menú lateral para un desenfoque más limpio y luminoso.",
                "Interfaz, interruptores nativos y Galería",
                "• Solución definitiva a los avisos falsos de Samsung Pass en la barra de direcciones y búsquedas sin afectar a Bitwarden, 1Password ni Google.\n\n• Interruptores nativos One UI en todas las pantallas de SBrowserX e iconos de alto contraste en el menú de complementos.\n\n• Margen superior de la cuadrícula vertical de la página de inicio ajustado a 54dp por defecto.\n\n• Selector de fondos de inicio directo en la Galería nativa en lugar del explorador de archivos.",
                "Copia de seguridad de extensiones y 20 idiomas",
                "• Las copias locales y de Google Drive ahora guardan y restauran automáticamente tus extensiones de Chrome con su estado.\n\n• Traducción completa de todas las nuevas opciones a 20 idiomas.",
                "De mi parte",
                "Este proyecto se desarrolla y mantiene totalmente gratis, por mi cuenta y en mi tiempo libre. Agradezco mucho tu comprensión y paciencia cuando las correcciones o nuevas ideas toman un poco más de tiempo.\n\nSi encuentras un error o quieres sugerir una función, el mejor lugar es GitHub Issues: en redes sociales y chats llegan demasiadas notificaciones y es fácil perder algo. ¡Gracias por usar SBrowserX y ayudar a mejorarlo! 😊",
                "Entendido, gracias",
                "↓ Desplázate hasta el final",
                "",
                "",
            };
            case "pt": return new String[] {
                "Novidades no SBrowserX",
                "★ Vidro dos menus, correção definitiva do Samsung Pass e Galeria",
                "• Dois controles independentes de transparência para o menu lateral e a janela de extensões (15%-95%), ativados por padrão em 50% e calibrados para combinar entre si. Ajuste em Configurações SBrowserX -> Aparência ou Layout e menu -> Transparência.\n\n• Removido o véu escuro atrás do menu lateral para um vidro muito mais limpo.",
                "Interface, botões nativos e Galeria",
                "• Fim definitivo dos avisos falsos do Samsung Pass na barra de endereços e buscas, mantendo Bitwarden, 1Password e Google intactos.\n\n• Interruptores nativos One UI em todas as telas do SBrowserX e ícones de alto contraste na janela de extensões.\n\n• Recuo superior da grade vertical da página inicial ajustado para 54dp por padrão.\n\n• Seletor de papel de parede abrindo diretamente a Galeria nativa.",
                "Restauração de extensões no backup e 20 idiomas",
                "• Backups locais e no Google Drive agora salvam e restauram automaticamente suas extensões do Chrome com o estado salvo.\n\n• Tradução completa de todas as novas opções em 20 idiomas.",
                "De mim",
                "Este projeto é desenvolvido e mantido totalmente de graça, por conta própria e no meu tempo livre. Agradeço muito pela compreensão e paciência quando correções ou novas ideias levam um pouco mais de tempo.\n\nSe encontrar um erro ou quiser sugerir um recurso, o melhor lugar é o GitHub Issues: em redes sociais e chats há notificações demais e algo pode passar despercebido. Obrigado por usar o SBrowserX e ajudar a torná-lo melhor! 😊",
                "Entendi, obrigado",
                "↓ Role até o final",
                "",
                "",
            };
            case "de": return new String[] {
                "Neu in SBrowserX",
                "★ Menü-Milchglas, Samsung-Pass-Fix & native Galerie",
                "• Zwei unabhängige Transparenzregler für Seitenmenü und Erweiterungsfenster (15%-95%), standardmäßig aktiviert bei 50% und aufeinander abgestimmt (SBrowserX-Einstellungen -> Darstellung sowie Layout & Menü -> Transparenz).\n\n• Dunkler Schleier hinter dem Seitenmenü entfernt für deutlich klareres Milchglas.",
                "Oberfläche, native Schalter & Galerie",
                "• Endgültige Behebung falscher Samsung-Pass-Hinweise in Adressleiste und Suche; Bitwarden, 1Password und Google funktionieren weiterhin einwandfrei.\n\n• Native One-UI-Schalter in allen SBrowserX-Menüs und kontrastreiche Symbole im Erweiterungsfenster.\n\n• Oberer Abstand des vertikalen Startseiten-Rasters standardmäßig auf 54dp erhöht.\n\n• Hintergrundbild-Auswahl öffnet direkt die native Galerie statt des Dateimanagers.",
                "Erweiterungs-Backup & 20 Sprachen",
                "• Lokale und Google-Drive-Backups sichern und stellen installierte Chrome-Erweiterungen samt Status jetzt automatisch wieder her.\n\n• Alle neuen Optionen vollständig in 20 Sprachen übersetzt.",
                "Von mir",
                "Dieses Projekt wird komplett kostenlos, eigenständig und in meiner Freizeit entwickelt und gepflegt. Vielen Dank für dein Verständnis und deine Geduld, wenn Fehlerbehebungen oder neue Ideen etwas mehr Zeit brauchen.\n\nWenn du einen Fehler findest oder eine Funktion vorschlagen möchtest, melde dich am besten über GitHub Issues: in sozialen Netzwerken und Chats gehen Nachrichten leicht unter. Danke, dass du SBrowserX nutzt und hilfst, es besser zu machen! 😊",
                "Verstanden, danke",
                "↓ Bis zum Ende scrollen",
                "",
                "",
            };
            case "fr": return new String[] {
                "Nouveautés dans SBrowserX",
                "★ Verre des menus, correctif Samsung Pass et Galerie native",
                "• Deux curseurs indépendants de transparence pour le menu latéral et la fenêtre des extensions (15%-95%), activés par défaut à 50% et calibrés ensemble (Paramètres SBrowserX -> Apparence et Disposition et menu -> Transparence).\n\n• Suppression du voile sombre derrière le menu latéral pour un flou plus lumineux.",
                "Interface, boutons natifs et Galerie",
                "• Correction définitive des alertes Samsung Pass dans la barre d'adresse et les recherches sans perturber Bitwarden, 1Password ou Google.\n\n• Interrupteurs natifs One UI partout dans SBrowserX et icônes à fort contraste dans le menu des extensions.\n\n• Marge supérieure de la grille verticale de la page d'accueil fixée à 54dp par défaut.\n\n• Sélection du fond d'écran directement depuis la Galerie native.",
                "Restauration des extensions et 20 langues",
                "• Les sauvegardes locales et Google Drive enregistrent et restaurent désormais automatiquement vos extensions Chrome.\n\n• Traduction complète de toutes les nouvelles options en 20 langues.",
                "De ma part",
                "Ce projet est développé et maintenu entièrement gratuitement, par mes propres moyens et sur mon temps libre. Je vous remercie vivement pour votre compréhension et votre patience lorsque les corrections ou nouvelles idées demandent un peu plus de temps.\n\nSi vous trouvez un bug ou souhaitez proposer une fonctionnalité, le mieux est d'écrire dans GitHub Issues : sur les réseaux sociaux et chats, les notifications sont trop nombreuses et on peut facilement rater un message. Merci d'utiliser SBrowserX et d'aider à l'améliorer ! 😊",
                "Compris, merci",
                "↓ Faites défiler jusqu'en bas",
                "",
                "",
            };
            case "it": return new String[] {
                "Novità in SBrowserX",
                "★ Vetro menu, fix definitivo Samsung Pass e Galleria nativa",
                "• Due controlli indipendenti di trasparenza per menu laterale e finestra estensioni (15%-95%), attivi di default al 50% e calibrati tra loro (Impostazioni SBrowserX -> Aspetto e Layout e menu -> Trasparenza).\n\n• Rimosso il velo scuro dietro il menu laterale per un effetto vetro più pulito.",
                "Interfaccia, interruttori nativi e Galleria",
                "• Rimossi definitivamente gli avvisi falsi di Samsung Pass nella barra indirizzi e nelle ricerche, lasciando intatti Bitwarden, 1Password e Google.\n\n• Interruttori nativi One UI in tutte le schermate SBrowserX e icone ad alto contrasto nelle estensioni.\n\n• Spaziatura superiore della griglia verticale della pagina iniziale impostata a 54dp.\n\n• Scelta sfondo direttamente dalla Galleria nativa.",
                "Ripristino estensioni nel backup e 20 lingue",
                "• I backup locali e Google Drive ora salvano e ripristinano automaticamente le estensioni Chrome installate.\n\n• Traduzione completa di tutte le nuove opzioni in 20 lingue.",
                "Da parte mia",
                "Questo progetto è sviluppato e mantenuto completamente gratis, da solo e nel mio tempo libero. Ti ringrazio molto per la comprensione e la pazienza se le correzioni o le nuove idee richiedono un po' più di tempo.\n\nSe trovi un errore o vuoi suggerire una funzione, il posto migliore è GitHub Issues: su social e chat arrivano troppe notifiche ed è facile perdere qualcosa. Grazie per usare SBrowserX e aiutare a migliorarlo! 😊",
                "Capito, grazie",
                "↓ Scorri fino in fondo",
                "",
                "",
            };
            case "pl": return new String[] {
                "Nowości w SBrowserX",
                "★ Szkło menu, pełna poprawka Samsung Pass i natywna Galeria",
                "• Dwa niezależne suwaki przezroczystości dla menu bocznego i okna dodatków (15%-95%), domyślnie włączone na 50% i skalibrowane względem siebie (Ustawienia SBrowserX -> Wygląd oraz Układ i menu -> Przezroczystość).\n\n• Usunięto ciemną zasłonę za menu bocznym, dzięki czemu rozmycie jest czyste i wyraźne.",
                "Interfejs, natywne przełączniki i Galeria",
                "• Ostateczne usunięcie fałszywych okienek Samsung Pass w pasku adresu i wyszukiwaniu bez wpływu na Bitwarden, 1Password czy Google.\n\n• Natywne przełączniki One UI na wszystkich ekranach SBrowserX oraz kontrastowe ikony w oknie dodatków.\n\n• Domyślny górny odstęp pionowej siatki strony startowej zwiększony do 54dp.\n\n• Wybór tapety strony startowej bezpośrednio z natywnej Galerii.",
                "Kopia zapasowa rozszerzeń i 20 języków",
                "• Kopie lokalne i Google Drive zapisują teraz i automatycznie przywracają zainstalowane rozszerzenia Chrome.\n\n• Dodano pełne tłumaczenie wszystkich nowych opcji na 20 języków.",
                "Ode mnie",
                "Projekt jest rozwijany i utrzymywany całkowicie za darmo, samodzielnie i w moim wolnym czasie. Będę bardzo wdzięczny za wyrozumiałość i cierpliwość, gdy poprawki lub nowe pomysły zajmują trochę więcej czasu.\n\nJeśli znajdziesz błąd lub chcesz zaproponować nową funkcję, najlepiej napisać w GitHub Issues: w mediach społecznościowych i na czatach przychodzi zbyt wiele powiadomień i łatwo coś przeoczyć. Dziękuję, że korzystasz z SBrowserX i pomagasz go ulepszać! 😊",
                "Rozumiem, dzięki",
                "↓ Przewiń do końca",
                "",
                "",
            };
            case "tr": return new String[] {
                "SBrowserX Yenilikleri",
                "★ Menü camı, kesin Samsung Pass düzeltmesi ve Galeri",
                "• Yan menü ve eklenti penceresi için iki bağımsız şeffaflık kaydırıcısı (15%-95%), varsayılan olarak %50 açık ve birbirine kalibre edildi (SBrowserX Ayarları -> Görünüm ve Düzen ve menü -> Şeffaflık).\n\n• Yan menü arkasındaki koyu perde kaldırılarak çok daha temiz bir cam efekti sağlandı.",
                "Arayüz, yerel anahtarlar ve Galeri",
                "• Adres çubuğunda ve aramalarda çıkan yanlış Samsung Pass uyarıları kesin olarak kaldırıldı; Bitwarden, 1Password ve Google sorunsuz çalışır.\n\n• Tüm SBrowserX ekranlarında yerel One UI anahtarları ve eklenti penceresinde yüksek kontrastlı simgeler.\n\n• Başlangıç sayfası dikey ızgara üst boşluğu varsayılan olarak 54dp yapıldı.\n\n• Duvar kağıdı seçici artık doğrudan yerel Galeriyi açar.",
                "Eklenti yedekleme geri yükleme ve 20 dil",
                "• Yerel ve Google Drive yedekleri artık yüklü Chrome eklentilerini durumlarıyla birlikte otomatik olarak geri yükler.\n\n• Tüm yeni ayarlar 20 dile eksiksiz çevrildi.",
                "Benden",
                "Bu proje tamamen ücretsiz olarak, kendi imkanlarımla ve boş zamanlarımda geliştirilip sürdürülüyor. Düzeltmeler veya yeni fikirler biraz daha fazla zaman aldığında göstereceğiniz anlayış ve sabır için çok teşekkür ederim.\n\nBir hata bulursanız veya yeni bir özellik önermek isterseniz en iyi yer GitHub Issues: sosyal medya ve sohbetlerde çok fazla bildirim geldiği için gözden kaçabiliyor. SBrowserX kullandığınız ve gelişmesine yardımcı olduğunuz için teşekkürler! 😊",
                "Anladım, teşekkürler",
                "↓ Sona kadar kaydırın",
                "",
                "",
            };
            case "ar": return new String[] {
                "الجديد في SBrowserX",
                "★ زجاج القوائم، حل نهائي لـ Samsung Pass والمعرض الأصلي",
                "• شريطا شفافية مستقلان للقائمة الجانبية ونافذة الإضافات (15%-95%)، مفعّلان افتراضياً عند 50% ومعايران ليتطابقا معاً (إعدادات SBrowserX -> المظهر أو التخطيط والقائمة -> الشفافية).\n\n• إزالة التعتيم الثقيل خلف القائمة الجانبية للحصول على زجاج أوضح.",
                "الواجهة والمفاتيح الأصلية والمعرض",
                "• حل نهائي لنوافذ Samsung Pass الكاذبة في شريط العناوين والبحث مع بقاء Bitwarden و1Password وGoogle تعمل بسلاسة.\n\n• مفاتيح One UI الأصلية في جميع شاشات SBrowserX وأيقونات عالية التباين في نافذة الإضافات.\n\n• زيادة الهامش العلوي للشبكة العمودية في صفحة البداية افتراضياً إلى 54dp.\n\n• اختيار خلفية الصفحة الرئيسية مباشرة من المعرض الأصلي.",
                "استعادة الإضافات في النسخ الاحتياطي و20 لغة",
                "• النسخ الاحتياطي المحلي وGoogle Drive يحفظان الآن إضافات Chrome المثبتة ويعيدان تثبيتها تلقائياً.\n\n• ترجمة كاملة لجميع الإعدادات الجديدة إلى 20 لغة.",
                "منّي إليكم",
                "يتم تطوير هذا المشروع وصيانته مجاناً بالكامل بجهدي الشخصي وفي وقت فراغي. أقدّر كثيراً تفهمكم وصبركم إذا استغرقت الإصلاحات أو الأفكار الجديدة وقتاً أطول قليلاً.\n\nإذا وجدت خطأ أو أردت اقتراح ميزة جديدة، فمن الأفضل الكتابة في GitHub Issues لأن كثرة الإشعارات في الشبكات الاجتماعية والدردشات تجعل من السهل تفويت الرسائل. شكراً لاستخدامكم SBrowserX ومساهمتكم في تحسينه! 😊",
                "فهمت، شكراً",
                "↓ مرر حتى النهاية",
                "",
                "",
            };
            case "fa": return new String[] {
                "تغییرات جدید SBrowserX",
                "★ شیشه منوها، رفع قطعی Samsung Pass و گالری اصلی",
                "• دو اسلایدر مستقل شفافیت برای منوی کناری و پنجره افزونه‌ها (15%-95%)، به‌طور پیش‌فرض روشن روی 50% و هماهنگ‌شده با هم (تنظیمات SBrowserX -> ظاهر یا چیدمان و منو -> شفافیت).\n\n• حذف لایه تاریک پشت منوی کناری برای شیشه شفاف‌تر.",
                "رابط کاربری، کلیدهای اصلی و گالری",
                "• رفع قطعی پنجره‌های کاذب Samsung Pass در نوار آدرس و جستجو بدون اختلال در Bitwarden، 1Password و Google.\n\n• کلیدهای اصلی One UI در تمام صفحات SBrowserX و آیکون‌های پرکنتراست در پنجره افزونه‌ها.\n\n• فاصله بالایی شبکه عمودی صفحه شروع به‌طور پیش‌فرض روی 54dp تنظیم شد.\n\n• انتخاب پس‌زمینه مستقیماً از گالری اصلی.",
                "بازیابی افزونه‌ها در بکاپ و 20 زبان",
                "• بکاپ محلی و Google Drive اکنون افزونه‌های نصب‌شده Chrome را به‌طور خودکار ذخیره و بازیابی می‌کنند.\n\n• ترجمه کامل تمام تنظیمات جدید به 20 زبان.",
                "از طرف من",
                "این پروژه کاملاً رایگان، به‌صورت مستقل و در اوقات فراغت من توسعه و پشتیبانی می‌شود. از درک و صبوری شما در زمانی که رفع خطاها یا ایده‌های جدید کمی بیشتر طول می‌کشد بسیار سپاسگزارم.\n\nاگر خطایی پیدا کردید یا پیشنهادی دارید، بهترین جا GitHub Issues است چون در شبکه‌های اجتماعی و چت‌ها اعلان‌ها زیاد است و ممکن است پیامی جا بماند. ممنون که از SBrowserX استفاده می‌کنید و به بهتر شدنش کمک می‌کنید! 😊",
                "متوجه شدم، ممنون",
                "↓ تا پایین پیمایش کنید",
                "",
                "",
            };
            case "hi": return new String[] {
                "SBrowserX में नया क्या है",
                "★ मेनू ग्लास, Samsung Pass का पक्का समाधान और गैलरी",
                "• साइड मेनू और एक्सटेंशन पॉपअप के लिए दो अलग पारदर्शिता स्लाइडर (15%-95%), डिफ़ॉल्ट रूप से 50% पर चालू और एक-दूसरे से मैच किए गए (SBrowserX सेटिंग्स -> रूप या लेआउट और मेनू -> पारदर्शिता)।\n\n• साइड मेनू के पीछे का गहरा पर्दा हटाया गया ताकि ब्लर साफ़ दिखे।",
                "इंटरफ़ेस, नेटिव स्विच और गैलरी",
                "• एड्रेस बार और सर्च में झूठे Samsung Pass पॉपअप पूरी तरह बंद; Bitwarden, 1Password और Google पहले की तरह काम करते हैं।\n\n• सभी SBrowserX स्क्रीन में नेटिव One UI स्विच और एक्सटेंशन पॉपअप में साफ़ हाई-कंट्रास्ट आइकन।\n\n• स्टार्ट पेज वर्टिकल ग्रिड का डिफ़ॉल्ट ऊपरी अंतर 54dp किया गया।\n\n• वॉलपेपर चुनने पर अब सीधे नेटिव गैलरी खुलती है।",
                "एक्सटेंशन बैकअप रीस्टोर और 20 भाषाएँ",
                "• लोकल और Google Drive बैकअप अब इंस्टॉल किए गए Chrome एक्सटेंशन को ऑटोमैटिक सेव और रीस्टोर करते हैं।\n\n• सभी नई सेटिंग्स का 20 भाषाओं में पूरा अनुवाद जोड़ा गया।",
                "मेरी ओर से",
                "यह प्रोजेक्ट पूरी तरह मुफ़्त, मेरे अपने प्रयासों से और खाली समय में विकसित और मेंटेन किया जाता है। सुधारों या नए विचारों में थोड़ा अधिक समय लगने पर आपकी समझ और धैर्य के लिए बहुत धन्यवाद।\n\nअगर आपको कोई बग मिले या नई सुविधा का सुझाव देना हो, तो GitHub Issues सबसे बेहतर जगह है क्योंकि सोशल मीडिया और चैट में बहुत सारे नोटिफिकेशन आते हैं। SBrowserX का उपयोग करने और इसे बेहतर बनाने में मदद करने के लिए धन्यवाद! 😊",
                "समझ गया, धन्यवाद",
                "↓ नीचे तक स्क्रॉल करें",
                "",
                "",
            };
            case "zh": return new String[] {
                "SBrowserX 更新内容",
                "★ 菜单磨砂玻璃、彻底修复 Samsung Pass 与原生相册",
                "• 新增侧边菜单和扩展弹窗两个独立透明度滑块（15%-95%），更新后默认开启并设为 50%，两者亮度精准匹配（可在 SBrowserX 设置 -> 外观 或 布局与菜单 -> 面板透明度 中调节）。\n\n• 移除侧边菜单背后的深色遮罩，磨砂玻璃更加通透干净。",
                "界面统一、原生开关与相册选择",
                "• 彻底修复地址栏和搜索时的 Samsung Pass 误弹窗，同时保持 Bitwarden、1Password、KeePassDX 和 Google 密码管理器正常工作。\n\n• 所有 SBrowserX 页面统一采用原生 One UI 开关，扩展弹窗图标在深浅主题下均清晰高对比。\n\n• 主页垂直网格顶部默认间距调整为 54dp。\n\n• 主页壁纸选择直接打开系统原生相册，不再跳转到文件管理器。",
                "扩展自动备份恢复与 20 种语言",
                "• 本地与 Google Drive 备份现已支持自动保存并恢复已安装的 Chrome 扩展及开关状态。\n\n• 补全全部 20 种语言的新增设置翻译。",
                "开发者寄语",
                "本项目完全免费，由我在业余时间独立开发和维护。如果修复问题或实现新想法需要多一点时间，非常感谢你的理解与耐心。\n\n如果你发现了问题或想提出新功能建议，最好在 GitHub Issues 中反馈：社交平台和群聊通知太多，很容易遗漏。感谢你使用 SBrowserX 并帮助它变得更好！😊",
                "明白了，谢谢",
                "↓ 向下滚动到底部",
                "",
                "",
            };
            case "ja": return new String[] {
                "SBrowserX の新機能",
                "★ メニューガラス調整、Samsung Pass完全修正、ネイティブギャラリー",
                "• サイドメニューと拡張機能ポップアップ用に2つの独立した透明度スライダー（15%-95%）を追加。更新後はデフォルトでオン・50%に設定され、明るさも統一されています（SBrowserX設定 -> 外観、または レイアウトとメニュー -> 透明度）。\n\n• サイドメニュー背後の暗いベールを削除し、クリアなすりガラスに改善しました。",
                "UI統一・ネイティブスイッチ・ギャラリー選択",
                "• アドレスバーや検索時の Samsung Pass の誤表示を完全に解消。Bitwarden、1Password、Google パスワードマネージャーはそのまま動作します。\n\n• すべての SBrowserX 画面で標準と同じ One UI スイッチを採用し、拡張機能ポップアップのアイコン視認性を向上。\n\n• スタートページ縦型グリッドの上部余白の初期値を 54dp に調整しました。\n\n• スタートページの壁紙選択でネイティブギャラリーが直接開くようになりました。",
                "拡張機能のバックアップ復元と20言語対応",
                "• ローカルおよび Google ドライブのバックアップで Chrome 拡張機能の自動保存・復元に対応しました。\n\n• すべての新しい設定を20言語に完全翻訳しました。",
                "開発者より",
                "このプロジェクトは完全に無料で、自分の空き時間に一人で開発・維持しています。修正や新しいアイデアの実装に少し時間がかかることもありますが、ご理解とご協力に感謝します。\n\nバグを見つけた場合や新機能の提案は、GitHub Issues にお願いします。SNSやチャットは通知が多く見落としやすいためです。SBrowserX をご利用いただきありがとうございます！😊",
                "了解しました",
                "↓ 最後までスクロールしてください",
                "",
                "",
            };
            case "ko": return new String[] {
                "SBrowserX 새로운 기능",
                "★ 메뉴 유리 효과 보정, Samsung Pass 완전 해결 및 기본 갤러리",
                "• 사이드 메뉴와 확장 프로그램 팝업용 독립 투명도 슬라이더 2개(15%-95%)를 추가했습니다. 업데이트 후 기본 켜짐·50%로 설정되며 두 창이 자연스럽게 맞춰집니다(SBrowserX 설정 -> 화면 또는 레이아웃 및 메뉴 -> 투명도).\n\n• 사이드 메뉴 뒤의 어두운 막을 제거해 훨씬 깔끔한 블러를 구현했습니다.",
                "UI 통일, 기본 스위치 및 갤러리 선택",
                "• 주소창과 검색 시 뜨던 Samsung Pass 오작동 팝업을 완전히 제거했으며 Bitwarden, 1Password, Google 비밀번호 관리자는 그대로 작동합니다.\n\n• 모든 SBrowserX 화면에 브라우저 기본 One UI 스위치를 적용하고 확장 프로그램 팝업 아이콘 대비를 개선했습니다.\n\n• 시작 페이지 세로 그리드 상단 여백 기본값을 54dp로 조정했습니다.\n\n• 시작 페이지 배경화면 선택 시 파일 관리자 대신 기본 갤러리가 바로 열립니다.",
                "확장 프로그램 백업 복원 및 20개 언어",
                "• 로컬 및 Google Drive 백업에서 설치된 Chrome 확장 프로그램과 상태를 자동으로 저장·복원합니다.\n\n• 모든 새 설정의 20개 언어 번역을 완료했습니다.",
                "개발자 한마디",
                "이 프로젝트는 완전히 무료로, 제가 여가 시간에 혼자 개발하고 유지하고 있습니다. 오류 수정이나 새로운 아이디어 구현에 시간이 조금 더 걸릴 때 이해해 주시고 기다려 주셔서 감사합니다.\n\n오류를 발견하거나 새 기능을 제안하고 싶다면 GitHub Issues에 남겨 주세요. SNS나 채팅은 알림이 너무 많아 놓치기 쉽습니다. SBrowserX를 사용해 주셔서 감사합니다! 😊",
                "확인했습니다",
                "↓ 끝까지 스크롤하세요",
                "",
                "",
            };
            case "id": return new String[] {
                "Yang Baru di SBrowserX",
                "★ Kaca Menu, Perbaikan Tuntas Samsung Pass & Galeri Asli",
                "• Dua penggeser transparansi terpisah untuk menu samping dan popup ekstensi (15%-95%), aktif otomatis di 50% dan dikalibrasi serasi (Pengaturan SBrowserX -> Tampilan atau Tata letak & menu -> Transparansi).\n\n• Lapisan gelap di belakang menu samping dihapus agar efek kaca lebih bersih.",
                "Antarmuka, Sakelar Asli & Galeri",
                "• Perbaikan tuntas popup palsu Samsung Pass di bilah alamat dan pencarian tanpa mengganggu Bitwarden, 1Password, atau Google.\n\n• Sakelar One UI asli di semua layar SBrowserX serta ikon kontras tinggi di popup ekstensi.\n\n• Jarak atas kisi vertikal halaman awal secara default diubah menjadi 54dp.\n\n• Pemilih wallpaper langsung membuka Galeri asli.",
                "Pemulihan Ekstensi Backup & 20 Bahasa",
                "• Backup lokal dan Google Drive kini otomatis menyimpan dan memulihkan ekstensi Chrome terpasang beserta statusnya.\n\n• Terjemahan lengkap semua pengaturan baru dalam 20 bahasa.",
                "Dari saya",
                "Proyek ini dikembangkan dan dipelihara sepenuhnya gratis secara mandiri di waktu luang saya. Terima kasih banyak atas pengertian dan kesabaran jika perbaikan atau ide baru membutuhkan sedikit lebih banyak waktu.\n\nJika kamu menemukan bug atau ingin menyarankan fitur baru, tempat terbaik adalah GitHub Issues karena notifikasi di media sosial dan chat terlalu banyak sehingga mudah terlewat. Terima kasih sudah menggunakan SBrowserX! 😊",
                "Mengerti, terima kasih",
                "↓ Gulir sampai bawah",
                "",
                "",
            };
            case "vi": return new String[] {
                "Có gì mới trong SBrowserX",
                "★ Kính mờ menu, sửa triệt để Samsung Pass & Thư viện gốc",
                "• Hai thanh trượt độ trong suốt độc lập cho menu bên và cửa sổ tiện ích (15%-95%), mặc định bật ở 50% và cân chỉnh đồng bộ (Cài đặt SBrowserX -> Giao diện hoặc Bố cục & menu -> Độ trong suốt).\n\n• Bỏ lớp phủ tối sau menu bên giúp kính mờ sáng và đẹp hơn.",
                "Giao diện, Công tắc gốc & Thư viện",
                "• Sửa triệt để thông báo Samsung Pass giả ở thanh địa chỉ và khi tìm kiếm, giữ nguyên Bitwarden, 1Password và Google.\n\n• Đồng bộ công tắc One UI gốc trên mọi màn hình SBrowserX và tăng độ tương phản biểu tượng trong cửa sổ tiện ích.\n\n• Khoảng cách trên của lưới dọc trang bắt đầu mặc định được đặt thành 54dp.\n\n• Chọn hình nền mở trực tiếp Thư viện gốc thay vì trình quản lý tệp.",
                "Khôi phục tiện ích từ sao lưu & 20 ngôn ngữ",
                "• Sao lưu cục bộ và Google Drive nay tự động lưu và khôi phục tiện ích Chrome đã cài cùng trạng thái.\n\n• Dịch đầy đủ toàn bộ cài đặt mới sang 20 ngôn ngữ.",
                "Từ mình",
                "Dự án này được mình phát triển và duy trì hoàn toàn miễn phí trong thời gian rảnh. Rất cảm ơn sự thông cảm và kiên nhẫn của bạn nếu việc sửa lỗi hoặc thêm tính năng mới mất thêm chút thời gian.\n\nNếu bạn phát hiện lỗi hoặc muốn đề xuất tính năng, nơi tốt nhất là GitHub Issues vì mạng xã hội và nhóm chat có quá nhiều thông báo nên rất dễ bị sót. Cảm ơn bạn đã sử dụng SBrowserX! 😊",
                "Đã hiểu, cảm ơn",
                "↓ Cuộn xuống cuối",
                "",
                "",
            };
            case "nl": return new String[] {
                "Nieuw in SBrowserX",
                "★ Menuglas, definitieve Samsung Pass-fix & eigen Galerij",
                "• Twee onafhankelijke transparantieschuifregelaars voor zijmenu en extensievenster (15%-95%), standaard ingeschakeld op 50% en op elkaar afgestemd (SBrowserX-instellingen -> Weergave of Indeling en menu -> Transparantie).\n\n• Donkere sluier achter het zijmenu verwijderd voor helderder matglas.",
                "Interface, standaard schakelaars & Galerij",
                "• Definitieve oplossing voor valse Samsung Pass-meldingen in adresbalk en zoekopdrachten zonder Bitwarden, 1Password of Google te verstoren.\n\n• Originele One UI-schakelaars in alle SBrowserX-schermen en contrastrijke pictogrammen in het extensievenster.\n\n• Bovenmarge van het verticale startpaginaraster standaard ingesteld op 54dp.\n\n• Achtergrond kiezen opent nu direct de eigen Galerij.",
                "Extensieherstel in back-up & 20 talen",
                "• Lokale en Google Drive-back-ups slaan nu geïnstalleerde Chrome-extensies op en herstellen ze automatisch.\n\n• Volledige vertaling van alle nieuwe instellingen in 20 talen.",
                "Van mij",
                "Dit project wordt volledig gratis, zelfstandig en in mijn vrije tijd ontwikkeld en onderhouden. Heel erg bedankt voor je begrip en geduld wanneer oplossingen of nieuwe ideeën iets meer tijd kosten.\n\nAls je een fout vindt of een functie wilt voorstellen, kun je dat het beste melden via GitHub Issues: op sociale media en in chats komen te veel meldingen binnen waardoor iets makkelijk gemist wordt. Bedankt dat je SBrowserX gebruikt! 😊",
                "Begrepen, bedankt",
                "↓ Scroll helemaal naar beneden",
                "",
                "",
            };
            case "sw": return new String[] {
                "Vipya katika SBrowserX",
                "★ Kioo cha menyu, suluhisho la Samsung Pass na Matunzio",
                "• Vidhibiti viwili huru vya uwazi kwa menyu ya pembeni na dirisha la viendelezi (15%-95%), vimewashwa kwa chaguo-msingi kwa 50% (Mipangilio ya SBrowserX -> Mwonekano au Mpangilio na menyu -> Uwazi).\n\n• Pazia jeusi nyuma ya menyu ya pembeni limeondolewa kwa uwazi safi zaidi.",
                "Mwonekano, swichi asili na Matunzio",
                "• Suluhisho kamili la arifa za uongo za Samsung Pass bila kuathiri Bitwarden, 1Password au Google.\n\n• Swichi asili za One UI katika skrini zote za SBrowserX na ikoni zenye utofautishaji mzuri.\n\n• Nafasi ya juu ya gridi wima ya ukurasa wa mwanzo sasa ni 54dp kwa chaguo-msingi.\n\n• Kuchagua mandhari sasa hufungua Matunzio moja kwa moja.",
                "Kurejesha viendelezi na lugha 20",
                "• Nakala rudufu za ndani na Google Drive sasa huhifadhi na kurejesha viendelezi vya Chrome kiotomatiki.\n\n• Tafsiri kamili ya mipangilio yote mipya katika lugha 20.",
                "Kutoka kwangu",
                "Mradi huu unatengenezwa na kudumishwa bure kabisa kwa juhudi zangu binafsi wakati wa mapumziko. Nashukuru sana kwa uelewa na uvumilivu wako ikiwa marekebisho au mawazo mapya yatachukua muda kidogo zaidi.\n\nUkipata hitilafu au unataka kupendekeza kipengele kipya, mahali bora zaidi ni GitHub Issues kwa sababu arifa za mitandao ya kijamii ni nyingi sana. Asante kwa kutumia SBrowserX! 😊",
                "Nimeelewa, asante",
                "↓ Sogeza hadi mwisho",
                "",
                "",
            };
            default: return new String[] {
                "What's New in SBrowserX",
                "★ Calibrated Menu Glass, Definitive Samsung Pass Fix & Native Gallery",
                "Refined the floating menus' frosted glass, permanently eliminated false Samsung Pass prompts, unified every toggle with Samsung Internet's native switches, and added automatic extension restoration to backups.\n\n• Two independent transparency controls: Side Menu and Extensions Popup now each have their own toggle and slider (15% to 95%). Both are enabled by default at 50% after updating and calibrated to match each other closely. You can adjust them anytime in SBrowserX Settings -> Appearance or in Settings -> Layout and menu -> Panel transparency and blur.\n\n• Removed the heavy dark veil behind the Side Menu: opening the menu no longer dims the wallpaper behind it into muddy gray, and turning the toggle off switches cleanly to a solid card.",
                "UI Polish, Native Switches & Gallery Picker",
                "• Definitive Samsung Pass fix: no more \"Pass IDs & passwords\" keyboard pill in the address bar or \"Move sign-in info to Samsung Pass?\" popups during searches, while Bitwarden, 1Password, Proton Pass, KeePassDX, and Google Password Manager keep working seamlessly.\n\n• Native One UI switches everywhere: all SBrowserX screens (Settings Hub, Extensions Manager, Start Page, Translator, Backup, and Transparency dialog) now use the exact same native switches as stock Samsung Internet.\n\n• Crisp high-contrast icons in the Extensions Popup: gear, close, pin, and overflow icons stay clearly visible at any transparency level in both Light and Dark themes.\n\n• Start Page vertical grid offset: default top offset increased to 54dp for cleaner spacing (adjustable in SBrowserX Settings -> Start Page).\n\n• Direct Gallery wallpaper picker: choosing a Start Page wallpaper now opens your native Gallery directly (and automatically falls back to Android's visual Photo Picker if the system routes to a file manager).",
                "Extension Backup Restore & 20 Languages",
                "• Automatic Chrome extensions restore in backups: local and Google Drive backups now save your installed Chrome extensions along with their enabled and Secret mode states, and automatically reinstall and restore them after reinstalling or moving to a new phone. All new and existing settings were also audited to ensure full backup coverage.\n\n• Full translations for all new settings across all 20 supported languages.",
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
