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
                "★ Установка сайтов как отдельных приложений",
                "Добавил полноценную установку любых сайтов на ваш смартфон в виде отдельных приложений прямо из браузера.\n\n• Любой сайт как приложение: теперь пункт «Добавить на → Установить приложение» работает для всех сайтов подряд, включая YouTube и обычные страницы, которые раньше предлагали только простой ярлык.\n\n• Полностью автономная работа: веб-приложения создаются и устанавливаются прямо на вашем устройстве, без привязки к серверам и аккаунту Samsung.\n\n• Собственное окно и иконка: каждый установленный сайт получает свою иконку в меню приложений и на рабочем столе и открывается в отдельном окне без лишних панелей браузера.",
                "Экран запуска и иконка веб-приложений",
                "• Иконка при открытии: при запуске установленного сайта на стартовом экране теперь сразу аккуратно отображается его иконка.\n\n• Тёмный экран запуска без вспышек: в тёмной теме и в режиме AMOLED экран загрузки веб-приложений сразу тёмный, без неприятной белой вспышки при открытии.",
                "Собственное имя приложения везде в системе",
                "• Единое отображение имени: исправлено отображение пользовательского названия браузера, которое вы задаёте при сборке в Morphe Manager.\n\n• Теперь выбранное имя корректно отображается не только на рабочем столе, но и везде в Android: в «Настройки → Приложения», в меню «Поделиться» и во всех системных списках.",
                "От меня",
                "Проект разрабатывается и поддерживается полностью бесплатно, своими силами и в свободное время. Буду очень благодарен за понимание и терпение, если на исправления или новые идеи уходит чуть больше времени.\n\nЕсли вы нашли ошибку или хотите предложить новую функцию, лучше всего писать в Issues на GitHub: в соцсетях и чатах приходит слишком много уведомлений, поэтому там легко что-то упустить. Спасибо, что пользуетесь SBrowserX и помогаете делать его лучше! 😊",
                "Спасибо, всё понятно",
                "↓ Пролистайте список до конца",
                "Закрытые issues",
                "",
            };
            case "uk": return new String[] {
                "Що нового в SBrowserX",
                "★ Встановлення сайтів як окремих програм",
                "Додав повноцінне встановлення будь-яких сайтів на ваш смартфон у вигляді окремих програм прямо з браузера.\n\n• Будь-який сайт як програма: тепер пункт «Додати на → Встановити програму» працює для всіх сайтів, зокрема YouTube і звичайних сторінок, які раніше створювали лише простий ярлик.\n\n• Повністю автономна робота: веб-програми створюються та встановлюються прямо на вашому пристрої без серверів та акаунта Samsung.\n\n• Власне вікно та іконка: кожен встановлений сайт отримує свою іконку в меню програм і на робочому столі та відкривається в окремому вікні без зайвих панелей браузера.",
                "Екран запуску та іконка веб-програм",
                "• Іконка під час відкриття: при запуску встановленого сайту на стартовому екрані тепер одразу охайно відображається його іконка.\n\n• Темний екран запуску без спалахів: у темній темі та режимі AMOLED екран завантаження веб-програм одразу темний, без неприємного білого спалаху.",
                "Власна назва програми всюди в системі",
                "• Єдине відображення назви: виправлено відображення власної назви браузера, яку ви задаєте під час збірки в Morphe Manager.\n\n• Тепер обрана назва коректно показується не лише на робочому столі, а й усюди в Android: у «Налаштування → Програми», у меню «Поділитися» та в усіх системних списках.",
                "Від мене",
                "Проєкт розробляється та підтримується повністю безкоштовно, власними силами й у вільний час. Буду дуже вдячний за розуміння і терпіння, якщо на виправлення чи нові ідеї йде трохи більше часу.\n\nЯкщо ви знайшли помилку або хочете запропонувати нову функцію, найкраще писати в Issues на GitHub: у соцмережах і чатах занадто багато сповіщень, тому там легко щось пропустити. Дякую, що користуєтеся SBrowserX і допомагаєте робити його кращим! 😊",
                "Дякую, все зрозуміло",
                "↓ Прогорніть список до кінця",
                "Закриті issues",
                "",
            };
            case "es": return new String[] {
                "Novedades en SBrowserX",
                "★ Instala cualquier sitio web como aplicación",
                "He añadido la instalación completa de sitios web como aplicaciones independientes directamente desde el navegador.\n\n• Cualquier sitio como app: la opción «Añadir a → Instalar aplicación» ahora funciona en todos los sitios web, incluidos YouTube y páginas normales que antes solo permitían crear un acceso directo.\n\n• Funcionamiento totalmente autónomo: las aplicaciones web se crean e instalan directamente en tu dispositivo, sin depender de los servidores ni de la cuenta de Samsung.\n\n• Ventana e icono propios: cada sitio instalado aparece con su propio icono en el cajón de aplicaciones y se abre en una ventana independiente sin barras innecesarias.",
                "Pantalla de inicio e icono de las apps web",
                "• Icono al abrir: al iniciar un sitio instalado, ahora se muestra su icono de forma nítida en la pantalla de carga.\n\n• Pantalla de inicio oscura sin destellos: en modo oscuro y AMOLED, la pantalla de apertura de las apps web es oscura desde el primer instante, sin destellos blancos.",
                "Nombre personalizado en todo el sistema",
                "• Nombre coherente en Android: he corregido cómo se muestra el nombre personalizado del navegador que eliges en Morphe Manager.\n\n• Ahora tu nombre elegido aparece correctamente no solo en el lanzador, sino también en Ajustes → Aplicaciones, en el menú Compartir y en todas las listas del sistema.",
                "De mi parte",
                "Este proyecto se desarrolla y mantiene totalmente gratis, por mi cuenta y en mi tiempo libre. Agradezco mucho tu comprensión y paciencia cuando las correcciones o nuevas ideas toman un poco más de tiempo.\n\nSi encuentras un error o quieres sugerir una función, el mejor lugar es GitHub Issues. ¡Gracias por usar SBrowserX y ayudar a mejorarlo! 😊",
                "Entendido, gracias",
                "↓ Desplázate hasta el final",
                "Issues cerrados",
                "",
            };
            case "pt": return new String[] {
                "Novidades no SBrowserX",
                "★ Instale qualquer site como aplicativo",
                "Adicionei a instalação completa de sites como aplicativos independentes diretamente pelo navegador.\n\n• Qualquer site como app: a opção «Adicionar a → Instalar aplicativo» agora funciona em todos os sites, incluindo o YouTube e páginas comuns que antes só criavam um atalho simples.\n\n• Funcionamento totalmente autônomo: os aplicativos web são criados e instalados diretamente no seu aparelho, sem depender dos servidores ou da conta Samsung.\n\n• Janela e ícone próprios: cada site instalado ganha seu próprio ícone na gaveta de aplicativos e abre em uma janela dedicada sem barras extras do navegador.",
                "Tela inicial e ícone dos apps web",
                "• Ícone ao abrir: ao iniciar um site instalado, o ícone dele agora aparece com nitidez na tela de abertura.\n\n• Tela inicial escura sem clarões: no modo escuro e AMOLED, a tela de abertura dos apps web já começa escura, sem aquele clarão branco incômodo.",
                "Nome personalizado em todo o sistema",
                "• Nome consistente no Android: corrigi a exibição do nome personalizado do navegador definido no Morphe Manager.\n\n• Agora o nome escolhido aparece corretamente não apenas na tela inicial, mas também em Configurações → Aplicativos, no menu Compartilhar e nas listas do sistema.",
                "De mim",
                "Este projeto é desenvolvido e mantido totalmente de graça, por conta própria e no meu tempo livre. Agradeço muito pela compreensão e paciência quando correções ou novas ideias levam um pouco mais de tempo.\n\nSe encontrar um bug ou quiser sugerir algo, o melhor lugar é o GitHub Issues. Obrigado por usar o SBrowserX e ajudar a melhorá-lo! 😊",
                "Entendi, obrigado",
                "↓ Role até o final",
                "Issues fechados",
                "",
            };
            case "de": return new String[] {
                "Neu in SBrowserX",
                "★ Jede Website als eigenständige App installieren",
                "Die vollständige Installation beliebiger Websites als eigenständige Android-Apps ist jetzt direkt aus dem Browser verfügbar.\n\n• Jede Seite als App: Die Option «Hinzufügen zu → App installieren» funktioniert nun auf allen Websites, auch auf YouTube und normalen Seiten, die bisher nur eine einfache Verknüpfung anboten.\n\n• Komplett eigenständig: Web-Apps werden direkt auf deinem Gerät erstellt und installiert, ganz ohne Samsung-Server oder Samsung-Konto.\n\n• Eigenes Fenster und Symbol: Jede installierte Website erhält ihr eigenes Symbol im App-Drawer und öffnet sich in einem eigenen Fenster ohne störende Browserleisten.",
                "Startbildschirm und Symbol für Web-Apps",
                "• App-Symbol beim Start: Beim Öffnen einer installierten Website wird nun direkt das passende Symbol auf dem Startbildschirm angezeigt.\n\n• Dunkler Startbildschirm ohne Blitzen: Im dunklen Design und im AMOLED-Modus startet die Web-App sofort mit dunklem Hintergrund ohne weißes Aufblitzen.",
                "Eigener App-Name überall im System",
                "• Einheitlicher Name unter Android: Ich habe die Anzeige des benutzerdefinierten Browsernamens aus dem Morphe Manager korrigiert.\n\n• Dein gewählter Name erscheint nun nicht nur auf dem Startbildschirm, sondern auch in den Android-Einstellungen unter Apps, im Teilen-Menü und in allen Systemlisten.",
                "Von mir",
                "Dieses Projekt entwickle und pflege ich komplett kostenlos, allein und in meiner Freizeit. Vielen Dank für dein Verständnis und deine Geduld, wenn Korrekturen oder neue Ideen etwas mehr Zeit brauchen.\n\nWenn du einen Fehler findest oder eine Idee hast, melde sie am besten in GitHub Issues. Danke, dass du SBrowserX nutzt und besser machst! 😊",
                "Verstanden, danke",
                "↓ Bis zum Ende scrollen",
                "Geschlossene Issues",
                "",
            };
            case "fr": return new String[] {
                "Nouveautés de SBrowserX",
                "★ Installez n'importe quel site comme application",
                "L'installation complète de n'importe quel site web en tant qu'application autonome est désormais disponible directement depuis le navigateur.\n\n• Tout site en application : l'option « Ajouter à → Installer l'application » fonctionne désormais sur tous les sites, y compris YouTube et les pages classiques qui ne proposaient qu'un simple raccourci.\n\n• Fonctionnement 100 % autonome : les applications web sont créées et installées directement sur votre appareil, sans dépendre des serveurs ni du compte Samsung.\n\n• Fenêtre et icône dédiées : chaque site installé reçoit sa propre icône dans le tiroir d'applications et s'ouvre dans une fenêtre dédiée sans barres superflues.",
                "Écran de lancement et icône des apps web",
                "• Icône au démarrage : lors de l'ouverture d'un site installé, son icône s'affiche désormais proprement sur l'écran de lancement.\n\n• Écran de lancement sombre sans flash blanc : en mode sombre et AMOLED, l'écran d'ouverture des apps web reste sombre dès la première image.",
                "Nom d'application personnalisé partout dans le système",
                "• Affichage unifié sur Android : j'ai corrigé l'affichage du nom personnalisé choisi dans Morphe Manager.\n\n• Le nom sélectionné apparaît désormais correctement non seulement sur l'écran d'accueil, mais aussi dans Paramètres → Applications, le menu Partager et les listes système.",
                "De ma part",
                "Ce projet est développé et maintenu entièrement gratuitement, seul et sur mon temps libre. Merci infiniment pour votre compréhension et votre patience lorsque les correctifs ou nouvelles idées prennent un peu plus de temps.\n\nSi vous trouvez un bug ou souhaitez proposer une idée, le meilleur endroit reste GitHub Issues. Merci d'utiliser SBrowserX et de m'aider à l'améliorer ! 😊",
                "Compris, merci",
                "↓ Faites défiler jusqu'en bas",
                "Issues fermés",
                "",
            };
            case "it": return new String[] {
                "Novità in SBrowserX",
                "★ Installa qualsiasi sito web come app",
                "Ho aggiunto l'installazione completa di qualsiasi sito web come applicazione indipendente direttamente dal browser.\n\n• Ogni sito come app: l'opzione «Aggiungi a → Installa app» ora funziona su tutti i siti, inclusi YouTube e le pagine normali che prima offrivano solo un semplice collegamento.\n\n• Funzionamento autonomo: le app web vengono create e installate direttamente sul tuo dispositivo, senza dipendere dai server o dall'account Samsung.\n\n• Finestra e icona dedicate: ogni sito installato riceve la propria icona nel drawer e si apre in una finestra dedicata senza barre superflue.",
                "Schermata di avvio e icona delle app web",
                "• Icona all'avvio: aprendo un sito installato, ora viene mostrata subito la sua icona nella schermata di avvio.\n\n• Avvio scuro senza lampi bianchi: in modalità scura e AMOLED la schermata iniziale delle app web è subito scura, senza fastidiosi lampi bianchi.",
                "Nome personalizzato dell'app ovunque nel sistema",
                "• Nome coerente su Android: ho sistemato la visualizzazione del nome personalizzato scelto in Morphe Manager.\n\n• Ora il nome scelto appare correttamente non solo nella schermata Home, ma anche in Impostazioni → App, nel menu Condividi e negli elenchi di sistema.",
                "Da parte mia",
                "Questo progetto è sviluppato e mantenuto completamente gratis, da solo e nel mio tempo libero. Grazie di cuore per la comprensione e la pazienza quando correzioni o nuove idee richiedono un po' più di tempo.\n\nSe trovi un bug o vuoi proporre una funzione, il posto migliore è GitHub Issues. Grazie per usare SBrowserX e aiutarmi a migliorarlo! 😊",
                "Capito, grazie",
                "↓ Scorri fino in fondo",
                "Issues chiusi",
                "",
            };
            case "pl": return new String[] {
                "Co nowego w SBrowserX",
                "★ Instaluj dowolną stronę jako osobną aplikację",
                "Dodałem pełną obsługę instalowania dowolnych stron internetowych jako samodzielnych aplikacji bezpośrednio z poziomu przeglądarki.\n\n• Każda strona jako aplikacja: opcja «Dodaj do → Zainstaluj aplikację» działa teraz na wszystkich stronach, w tym na YouTube i zwykłych witrynach, które wcześniej pozwalały tylko na zwykły skrót.\n\n• Pełna niezależność: aplikacje internetowe są tworzone i instalowane bezpośrednio na Twoim telefonie, bez serwerów i konta Samsung.\n\n• Własne okno i ikona: każda zainstalowana strona otrzymuje własną ikonę na ekranie głównym i otwiera się w osobnym oknie bez zbędnych pasków.",
                "Ekran startowy i ikona aplikacji webowych",
                "• Ikona przy uruchamianiu: podczas otwierania zainstalowanej strony na ekranie startowym od razu wyświetla się jej ikona.\n\n• Ciemny ekran startowy bez błysków: w trybie ciemnym i AMOLED ekran ładowania aplikacji webowych jest od razu ciemny, bez białego błysku.",
                "Własna nazwa aplikacji w całym systemie",
                "• Spójna nazwa w Androidzie: poprawiłem wyświetlanie własnej nazwy przeglądarki ustawianej w Morphe Manager.\n\n• Wybrana nazwa wyświetla się teraz poprawnie nie tylko na ekranie głównym, ale też w Ustawienia → Aplikacje, w menu Udostępnij i na wszystkich listach systemowych.",
                "Ode mnie",
                "Projekt rozwijam i utrzymuję całkowicie za darmo, samodzielnie i w wolnym czasie. Bardzo dziękuję za wyrozumiałość i cierpliwość, gdy poprawki lub nowe pomysły wymagają nieco więcej czasu.\n\nJeśli znajdziesz błąd lub chcesz zaproponować funkcję, najlepiej napisz w GitHub Issues. Dziękuję za korzystanie z SBrowserX! 😊",
                "Rozumiem, dzięki",
                "↓ Przewiń do końca",
                "Zamknięte issues",
                "",
            };
            case "tr": return new String[] {
                "SBrowserX Yenilikleri",
                "★ Herhangi Bir Siteyi Bağımsız Uygulama Olarak Yükle",
                "Artık herhangi bir web sitesini doğrudan tarayıcıdan bağımsız bir Android uygulaması olarak yükleyebilirsiniz.\n\n• Her site bir uygulama: «Şuraya ekle → Uygulamayı yükle» seçeneği artık YouTube ve daha önce yalnızca kısayol sunan normal sayfalar dahil tüm sitelerde çalışır.\n\n• Tamamen bağımsız: web uygulamaları doğrudan cihazınızda oluşturulup yüklenir, Samsung sunucularına veya hesabına ihtiyaç duymaz.\n\n• Kendi penceresi ve simgesi: yüklenen her site uygulama çekmecesinde kendi simgesini alır ve gereksiz tarayıcı çubukları olmadan ayrı bir pencerede açılır.",
                "Web Uygulaması Açılış Ekranı ve Simgesi",
                "• Açılışta uygulama simgesi: yüklenen bir site açılırken açılış ekranında artık kendi simgesi düzgün şekilde görünür.\n\n• Parlamasız koyu açılış ekranı: Koyu modda ve AMOLED modda web uygulamalarının açılış ekranı beyaz parlama olmadan doğrudan koyu açılır.",
                "Sistem Genelinde Özel Uygulama Adı",
                "• Android genelinde tutarlı ad: Morphe Manager üzerinden belirlediğiniz özel tarayıcı adının görünümünü düzelttim.\n\n• Seçtiğiniz ad artık yalnızca ana ekranda değil, Ayarlar → Uygulamalar bölümünde, Paylaş menüsünde ve tüm sistem listelerinde doğru görünür.",
                "Benden",
                "Bu projeyi tamamen ücretsiz, tek başıma ve boş zamanlarımda geliştirip sürdürüyorum. Düzeltmeler veya yeni fikirler biraz zaman aldığında gösterdiğiniz anlayış ve sabır için çok teşekkür ederim.\n\nBir hata bulursan veya önerin varsa en iyi yer GitHub Issues. SBrowserX'i kullandığın ve geliştirmeme yardım ettiğin için teşekkürler! 😊",
                "Anladım, teşekkürler",
                "↓ Devam etmek için aşağı kaydırın",
                "Kapatılan issues",
                "",
            };
            case "ar": return new String[] {
                "الجديد في SBrowserX",
                "★ تثبيت أي موقع ويب كتطبيق مستقل",
                "أضفت إمكانية تثبيت أي موقع ويب كتطبيق أندرويد مستقل بالكامل مباشرة من داخل المتصفح.\n\n• أي موقع كتطبيق: أصبح خيار «إضافة إلى ← تثبيت التطبيق» يعمل على جميع المواقع، بما في ذلك يوتيوب والصفحات العادية التي كانت تتيح اختصاراً فقط.\n\n• عمل مستقل بالكامل: يتم إنشاء وتثبيت تطبيقات الويب مباشرة على جهازك دون الحاجة إلى خوادم أو حساب سامسونج.\n\n• نافذة وأيقونة خاصة: يحصل كل موقع مثبت على أيقونته الخاصة في قائمة التطبيقات ويفتح في نافذة مستقلة دون أشرطة المتصفح الزائدة.",
                "شاشة التشغيل وأيقونة تطبيقات الويب",
                "• الأيقونة عند الفتح: عند تشغيل أي موقع مثبت، تظهر أيقونته بوضوح على شاشة البدء.\n\n• شاشة بدء داكنة دون وميض أبيض: في الوضع الداكن ووضع AMOLED، تفتح تطبيقات الويب بخلفية داكنة فوراً دون وميض أبيض مزعج.",
                "اسم التطبيق المخصص في جميع أنحاء النظام",
                "• عرض موحد للاسم في أندرويد: أصلحت مشكلة عرض اسم المتصفح المخصص الذي تختاره في Morphe Manager.\n\n• يظهر الاسم الذي اخترته الآن بشكل صحيح ليس فقط على الشاشة الرئيسية، بل أيضاً في الإعدادات ← التطبيقات وقائمة المشاركة وجميع قوائم النظام.",
                "مني",
                "أطور هذا المشروع وأدعمه مجاناً بالكامل بمجهودي الشخصي وفي وقت فراغي. أقدر جداً تفهمكم وصبركم عندما تستغرق الإصلاحات أو الأفكار الجديدة وقتاً إضافياً.\n\nإذا وجدت مشكلة أو لديك اقتراح، فأفضل مكان هو GitHub Issues. شكراً لاستخدامك SBrowserX ومساعدتك في تحسينه! 😊",
                "حسناً، شكراً",
                "↓ مرر للأسفل للمتابعة",
                "Issues المغلقة",
                "",
            };
            case "fa": return new String[] {
                "تغییرات جدید SBrowserX",
                "★ نصب هر وب‌سایت به عنوان برنامه مستقل",
                "امکان نصب کامل هر وب‌سایت به عنوان یک برنامه مستقل اندروید را مستقیماً از داخل مرورگر اضافه کردم.\n\n• هر سایت یک برنامه: گزینه «افزودن به ← نصب برنامه» اکنون روی همه سایت‌ها از جمله یوتیوب و صفحات عادی که قبلاً فقط میانبر می‌ساختند کار می‌کند.\n\n• کاملاً مستقل: برنامه‌های وب مستقیماً روی دستگاه شما ساخته و نصب می‌شوند و نیازی به سرور یا حساب سامسونگ ندارند.\n\n• پنجره و آیکون اختصاصی: هر سایت نصب‌شده آیکون خود را در فهرست برنامه‌ها می‌گیرد و در یک پنجره جداگانه بدون نوارهای اضافه باز می‌شود.",
                "صفحه شروع و آیکون برنامه‌های وب",
                "• نمایش آیکون هنگام باز شدن: هنگام اجرای سایت نصب‌شده، آیکون آن به درستی در صفحه شروع نمایش داده می‌شود.\n\n• صفحه شروع تیره بدون چشمک سفید: در حالت تیره و AMOLED، صفحه بارگذاری برنامه‌های وب بلافاصله تیره باز می‌شود و دیگر فلش سفید ندارد.",
                "نام سفارشی برنامه در کل سیستم",
                "• نمایش یکپارچه نام در اندروید: نمایش نام سفارشی مرورگر که در Morphe Manager انتخاب می‌کنید را اصلاح کردم.\n\n• نام انتخابی شما اکنون نه تنها در صفحه اصلی، بلکه در تنظیمات ← برنامه‌ها، منوی اشتراک‌گذاری و همه فهرست‌های سیستم درست نمایش داده می‌شود.",
                "از طرف من",
                "این پروژه را کاملاً رایگان، به تنهایی و در وقت آزادم توسعه می دهم. از درک و صبوری شما وقتی رفع خطاها یا ایده های جدید کمی بیشتر زمان می برد صمیمانه سپاسگزارم.\n\nبرای گزارش خطا یا پیشنهاد، بهترین جا GitHub Issues است. ممنون که از SBrowserX استفاده می کنید! 😊",
                "متوجه شدم، ممنون",
                "↓ برای ادامه به پایین بروید",
                "Issues بسته شده",
                "",
            };
            case "hi": return new String[] {
                "SBrowserX में नया क्या है",
                "★ किसी भी वेबसाइट को अलग ऐप के रूप में इंस्टॉल करें",
                "अब ब्राउज़र से ही किसी भी वेबसाइट को एक अलग Android ऐप के रूप में इंस्टॉल किया जा सकता है।\n\n• हर साइट एक ऐप: «जोड़ें → ऐप इंस्टॉल करें» विकल्प अब YouTube और उन सामान्य वेबसाइटों पर भी काम करता है जो पहले केवल शॉर्टकट देती थीं।\n\n• पूरी तरह स्वतंत्र: वेब ऐप सीधे आपके डिवाइस पर बनते और इंस्टॉल होते हैं, बिना Samsung सर्वर या खाते पर निर्भर रहे।\n\n• अलग विंडो और आइकन: हर इंस्टॉल की गई साइट को ऐप ड्रॉअर में अपना आइकन मिलता है और वह बिना अतिरिक्त ब्राउज़र बार के अलग विंडो में खुलती है।",
                "वेब ऐप लॉन्च स्क्रीन और आइकन",
                "• खुलते समय आइकन: इंस्टॉल की गई साइट खोलने पर अब लॉन्च स्क्रीन पर उसका आइकन साफ दिखाई देता है।\n\n• बिना सफेद चमक के डार्क लॉन्च स्क्रीन: डार्क मोड और AMOLED मोड में वेब ऐप अब बिना किसी सफेद फ्लैश के सीधे डार्क स्क्रीन के साथ खुलते हैं।",
                "पूरे सिस्टम में कस्टम ऐप नाम",
                "• Android में हर जगह सही नाम: Morphe Manager में चुने गए कस्टम ब्राउज़र नाम के दिखने की समस्या ठीक कर दी गई है।\n\n• अब आपका चुना हुआ नाम न केवल होम स्क्रीन पर, बल्कि सेटिंग्स → ऐप्स, शेयर मेन्यू और सभी सिस्टम सूचियों में भी सही दिखता है।",
                "मेरी तरफ से",
                "मैं यह प्रोजेक्ट पूरी तरह मुफ्त, अकेले और अपने खाली समय में बनाता व संभालता हूं। सुधार या नए फीचर्स में थोड़ा समय लगने पर आपकी समझदारी और धैर्य के लिए दिल से धन्यवाद।\n\nबग या सुझाव के लिए सबसे अच्छी जगह GitHub Issues है। SBrowserX इस्तेमाल करने के लिए धन्यवाद! 😊",
                "समझ गया, धन्यवाद",
                "↓ आगे बढ़ने के लिए नीचे स्क्रॉल करें",
                "बंद किए गए issues",
                "",
            };
            case "zh": return new String[] {
                "SBrowserX 更新日志",
                "★ 将任意网站安装为独立应用",
                "现已支持直接从浏览器将任意网站安装为独立的 Android 应用。\n\n• 任意网站都能装成应用：现在「添加到 → 安装应用」适用于所有网站，包括 YouTube 以及以前只能添加快捷方式的普通网页。\n\n• 完全独立运行：网页应用直接在你的设备上生成并安装，无需依赖三星服务器或三星账号。\n\n• 独立窗口与图标：每个已安装的网站都会在桌面和应用抽屉拥有自己的图标，并在独立窗口中打开，没有多余的浏览器栏。",
                "网页应用启动画面与图标",
                "• 启动显示图标：打开已安装的网站时，启动画面现在会清晰显示该应用的图标。\n\n• 深色与 AMOLED 无白屏闪烁：在深色模式和 AMOLED 模式下，网页应用启动画面会直接保持深色，不再出现刺眼的白屏闪烁。",
                "系统全局自定义应用名称修复",
                "• 全系统统一名称：修复了在 Morphe Manager 中设置的自定义浏览器名称在系统内显示不一致的问题。\n\n• 现在你设置的名称不仅显示在桌面，也会正确显示在系统「设置 → 应用」、分享菜单以及所有系统应用列表中。",
                "来自作者",
                "本项目由我利用业余时间独立且完全免费地开发和维护。当修复问题或实现新想法需要多一点时间时，非常感谢大家的理解与耐心等待。\n\n如发现问题或有功能建议，欢迎在 GitHub Issues 提交。感谢使用 SBrowserX 并帮助它变得更好！😊",
                "知道了，谢谢",
                "↓ 请向下滚动到底部",
                "已关闭的 issues",
                "",
            };
            case "ja": return new String[] {
                "SBrowserX の新機能",
                "★ あらゆるウェブサイトを独立アプリとしてインストール",
                "ブラウザから任意のウェブサイトを独立した Android アプリとしてインストールできる機能を追加しました。\n\n• すべてのサイトをアプリ化：「追加 → アプリをインストール」が、YouTube やこれまでショートカットしか作れなかった通常のサイトでも使えるようになりました。\n\n• 完全に端末内で完結：ウェブアプリは Samsung のサーバーやアカウントに頼らず、端末上で直接作成・インストールされます。\n\n• 専用ウィンドウとアイコン：インストールしたサイトは専用のアイコンを持ち、余計なブラウザバーのない独立ウィンドウで開きます。",
                "ウェブアプリの起動画面とアイコン",
                "• 起動時のアイコン表示：インストールしたサイトを開く際、起動画面にアプリのアイコンがしっかり表示されるようになりました。\n\n• 白い閃光のないダーク起動画面：ダークモードおよび AMOLED モードでは、ウェブアプリの起動画面が最初から暗くなり、白いフラッシュを防ぎます。",
                "システム全体でのカスタムアプリ名対応",
                "• Android 全体で統一された名前：Morphe Manager で設定したカスタムブラウザ名の表示を修正しました。\n\n• 設定した名前はホーム画面だけでなく、「設定 → アプリ」、共有メニュー、システム一覧のすべてに正しく表示されます。",
                "作者より",
                "このプロジェクトは空き時間を使い、個人で完全無料にて開発・維持しています。修正や新機能に少し時間がかかることもありますが、ご理解と温かいお待ちに心から感謝します。\n\n不具合報告や機能提案は GitHub Issues へお寄せください。SBrowserX をお使いいただきありがとうございます！😊",
                "わかりました",
                "↓ 下までスクロールしてください",
                "解決済みの issues",
                "",
            };
            case "ko": return new String[] {
                "SBrowserX 새로운 기능",
                "★ 모든 웹사이트를 독립 앱으로 설치",
                "브라우저에서 원하는 웹사이트를 독립된 Android 앱으로 바로 설치할 수 있는 기능을 추가했습니다.\n\n• 모든 사이트 앱 설치 지원: 이제 «추가 → 앱 설치» 기능이 YouTube와 기존에 바로가기만 제공하던 일반 웹사이트에서도 모두 동작합니다.\n\n• 완전한 독립 동작: 웹 앱이 삼성 서버나 계정 없이 기기 자체에서 직접 생성되고 설치됩니다.\n\n• 전용 창과 아이콘: 설치된 웹사이트마다 홈 화면과 앱 서랍에 고유 아이콘이 생기며, 불필요한 브라우저 바 없이 전용 창으로 열립니다.",
                "웹 앱 시작 화면 및 아이콘",
                "• 실행 시 아이콘 표시: 설치한 웹사이트를 열 때 시작 화면에 해당 앱 아이콘이 깔끔하게 표시됩니다.\n\n• 흰 화면 깜빡임 없는 다크 시작 화면: 다크 모드 및 AMOLED 모드에서 웹 앱을 열 때 흰색 깜빡임 없이 바로 어두운 시작 화면으로 열립니다.",
                "시스템 전체 사용자 지정 앱 이름 수정",
                "• Android 전반의 일관된 이름 표시: Morphe Manager에서 지정한 사용자 지정 브라우저 이름 표시를 수정했습니다.\n\n• 이제 선택한 이름이 홈 화면뿐만 아니라 설정 → 애플리케이션, 공유 메뉴 및 모든 시스템 목록에서도 정확하게 표시됩니다.",
                "개발자 한마디",
                "이 프로젝트는 여가 시간에 혼자서 완전 무료로 개발하고 유지하고 있습니다. 수정이나 새 아이디어에 시간이 조금 더 걸리더라도 너그러이 이해하고 기다려 주셔서 진심으로 감사합니다.\n\n버그 제보나 기능 제안은 GitHub Issues에 남겨 주세요. SBrowserX를 사용해 주셔서 감사합니다! 😊",
                "확인했습니다",
                "↓ 끝까지 아래로 스크롤하세요",
                "해결된 issues",
                "",
            };
            case "id": return new String[] {
                "Yang Baru di SBrowserX",
                "★ Instal Situs Web Mana Pun sebagai Aplikasi Mandiri",
                "Kini Anda dapat menginstal situs web apa pun sebagai aplikasi Android mandiri langsung dari browser.\n\n• Semua situs bisa jadi aplikasi: opsi «Tambahkan ke → Instal aplikasi» kini bekerja di semua situs, termasuk YouTube dan halaman biasa yang sebelumnya hanya membuat pintasan.\n\n• Sepenuhnya mandiri: aplikasi web dibuat dan dipasang langsung di perangkat Anda tanpa bergantung pada server atau akun Samsung.\n\n• Jendela dan ikon sendiri: setiap situs yang dipasang memiliki ikon sendiri di laci aplikasi dan terbuka di jendela khusus tanpa bilah browser tambahan.",
                "Layar Pembuka & Ikon Aplikasi Web",
                "• Ikon saat dibuka: saat membuka situs yang sudah dipasang, ikonnya kini tampil rapi di layar pembuka.\n\n• Layar pembuka gelap tanpa kilatan putih: di mode gelap dan AMOLED, layar awal aplikasi web langsung gelap tanpa kilatan putih yang mengganggu.",
                "Nama Aplikasi Kustom di Seluruh Sistem",
                "• Nama konsisten di Android: saya memperbaiki tampilan nama browser kustom yang Anda atur di Morphe Manager.\n\n• Kini nama pilihan Anda muncul dengan benar tidak hanya di layar utama, tetapi juga di Pengaturan → Aplikasi, menu Bagikan, dan seluruh daftar sistem.",
                "Dari saya",
                "Proyek ini saya kembangkan dan rawat sepenuhnya gratis, sendiri, dan di waktu luang. Terima kasih banyak atas pengertian dan kesabarannya jika perbaikan atau ide baru butuh sedikit waktu lebih.\n\nJika menemukan bug atau punya saran, tempat terbaik adalah GitHub Issues. Terima kasih telah menggunakan SBrowserX! 😊",
                "Mengerti, terima kasih",
                "↓ Gulir ke bawah untuk melanjutkan",
                "Issues yang ditutup",
                "",
            };
            case "vi": return new String[] {
                "Có gì mới trong SBrowserX",
                "★ Cài đặt mọi trang web thành ứng dụng độc lập",
                "Giờ đây bạn có thể cài đặt bất kỳ trang web nào thành ứng dụng Android độc lập ngay từ trình duyệt.\n\n• Mọi trang web đều thành ứng dụng: tùy chọn «Thêm vào → Cài đặt ứng dụng» giờ hoạt động trên tất cả trang web, kể cả YouTube và các trang thông thường trước đây chỉ tạo lối tắt.\n\n• Hoạt động hoàn toàn độc lập: ứng dụng web được tạo và cài trực tiếp trên máy bạn, không phụ thuộc máy chủ hay tài khoản Samsung.\n\n• Cửa sổ và biểu tượng riêng: mỗi trang đã cài đều có biểu tượng riêng và mở trong cửa sổ riêng biệt, không có thanh trình duyệt thừa.",
                "Màn hình khởi chạy & biểu tượng ứng dụng web",
                "• Hiển thị biểu tượng khi mở: khi mở trang web đã cài, biểu tượng của trang giờ hiển thị rõ ràng trên màn hình chờ.\n\n• Màn hình chờ tối không chớp trắng: ở chế độ Tối và AMOLED, màn hình khởi chạy ứng dụng web giữ nền tối ngay lập tức, không bị nháy trắng.",
                "Tên ứng dụng tùy chỉnh đồng bộ toàn hệ thống",
                "• Hiển thị thống nhất trên Android: tôi đã sửa lỗi hiển thị tên trình duyệt tùy chỉnh do bạn đặt trong Morphe Manager.\n\n• Tên bạn chọn giờ hiển thị chính xác không chỉ ở màn hình chính mà còn trong Cài đặt → Ứng dụng, menu Chia sẻ và mọi danh sách hệ thống.",
                "Từ tôi",
                "Dự án này được tôi phát triển và duy trì hoàn toàn miễn phí, một mình và trong thời gian rảnh. Cảm ơn bạn rất nhiều vì sự thông cảm và kiên nhẫn khi các bản sửa lỗi hoặc ý tưởng mới cần thêm chút thời gian.\n\nNếu bạn gặp lỗi hoặc muốn góp ý, nơi tốt nhất là GitHub Issues. Cảm ơn bạn đã dùng SBrowserX! 😊",
                "Đã hiểu, cảm ơn",
                "↓ Cuộn xuống cuối để tiếp tục",
                "Issues đã đóng",
                "",
            };
            case "nl": return new String[] {
                "Nieuw in SBrowserX",
                "★ Elke website installeren als losse app",
                "Volledige ondersteuning toegevoegd om elke website rechtstreeks vanuit de browser als een zelfstandige Android-app te installeren.\n\n• Elke site als app: «Toevoegen aan → App installeren» werkt nu op alle websites, inclusief YouTube en gewone pagina's die voorheen alleen een snelkoppeling aanmaakten.\n\n• Volledig zelfstandig: web-apps worden direct op je toestel aangemaakt en geïnstalleerd, zonder Samsung-servers of Samsung-account.\n\n• Eigen venster en pictogram: elke geïnstalleerde site krijgt een eigen pictogram in je app-overzicht en opent in een eigen venster zonder overbodige browserbalken.",
                "Opstartscherm en pictogram van web-apps",
                "• Pictogram bij openen: bij het starten van een geïnstalleerde website wordt het bijbehorende pictogram nu netjes op het opstartscherm getoond.\n\n• Donker opstartscherm zonder flits: in de donkere modus en AMOLED-modus start een web-app direct met een donker scherm, zonder felle witte flits.",
                "Aangepaste app-naam overal in Android",
                "• Consistente naam in het hele systeem: ik heb de weergave van de aangepaste browsernaam uit Morphe Manager hersteld.\n\n• Je gekozen naam verschijnt nu niet alleen op het startscherm, maar ook in Instellingen → Apps, het deelmenu en alle systeemlijsten.",
                "Van mij",
                "Dit project ontwikkel en onderhoud ik volledig gratis, alleen en in mijn vrije tijd. Heel erg bedankt voor je begrip en geduld wanneer fixes of nieuwe ideeën iets meer tijd kosten.\n\nAls je een fout vindt of een idee hebt, is GitHub Issues de beste plek. Bedankt voor het gebruiken van SBrowserX! 😊",
                "Begrepen, bedankt",
                "↓ Scroll omlaag om door te gaan",
                "Gesloten issues",
                "",
            };
            case "sw": return new String[] {
                "Mapya katika SBrowserX",
                "★ Sakinisha Tovuti Yoyote kama Programu Kamili",
                "Nimeongeza uwezo wa kusakinisha tovuti yoyote kama programu ya kujitegemea ya Android moja kwa moja kutoka kwenye kivinjari.\n\n• Tovuti yoyote kama programu: chaguo la «Ongeza kwenye → Sakinisha programu» sasa linafanya kazi kwa tovuti zote, ikiwemo YouTube na kurasa za kawaida ambazo awali ziliweka njia ya mkato tu.\n\n• Inajitegemea kikamilifu: programu za wavuti zinatengenezwa na kusakinishwa moja kwa moja kwenye simu yako bila kutegemea seva au akaunti ya Samsung.\n\n• Dirisha na aikoni yake: kila tovuti iliyosakinishwa inapata aikoni yake kwenye orodha ya programu na kufunguka katika dirisha lake bila pau za ziada za kivinjari.",
                "Skrini ya Kuanza na Aikoni ya Programu za Wavuti",
                "• Aikoni wakati wa kufungua: unapofungua tovuti iliyosakinishwa, aikoni yake sasa inaonekana vizuri kwenye skrini ya kuanza.\n\n• Skrini nyeusi ya kuanza bila mwanga mweupe: katika hali ya giza na AMOLED, programu za wavuti zinafunguka na skrini nyeusi moja kwa moja bila mwako mweupe.",
                "Jina Maalum la Programu Kila Mahali Kwenye Mfumo",
                "• Jina sawa kwenye Android yote: nimerekebisha jinsi jina maalum la kivinjari unaloweka kwenye Morphe Manager linavyoonekana.\n\n• Sasa jina ulilochagua linaonekana kwa usahihi si tu kwenye skrini ya kwanza, bali pia katika Mipangilio → Programu, menyu ya Shiriki na orodha zote za mfumo.",
                "Kutoka kwangu",
                "Mradi huu ninauendeleza na kuutunza bure kabisa, peke yangu na kwa muda wangu wa ziada. Asante sana kwa uelewa na uvumilivu wako pale marekebisho au mawazo mapya yanapochukua muda kidogo zaidi.\n\nUkipata hitilafu au una pendekezo, sehemu bora ni GitHub Issues. Asante kwa kutumia SBrowserX! 😊",
                "Nimeelewa, asante",
                "↓ Sogeza chini ili kuendelea",
                "Issues zilizofungwa",
                "",
            };
            default: return new String[] {
                "What's New in SBrowserX",
                "★ Install Any Website as a Standalone App",
                "Added full support for installing any website as a standalone Android app directly from the browser.\n\n• Any site as an app: «Add to → Install app» now works on all websites, including YouTube and regular pages that previously only offered a basic shortcut.\n\n• Completely self-contained: web apps are built and installed directly on your device with no dependence on Samsung servers or a Samsung account.\n\n• Dedicated window and icon: each installed site gets its own icon in your app drawer and home screen and opens in a clean standalone window without extra browser bars.",
                "Web App Launch Screen & Icon",
                "• Icon on launch: opening an installed website now cleanly displays its app icon on the launch screen.\n\n• Dark launch screen without white flashes: in Dark Mode and AMOLED mode, web apps now start with a dark launch screen right away instead of flashing bright white.",
                "Custom App Name Everywhere in Android",
                "• Consistent system-wide naming: I fixed how the custom browser name configured in Morphe Manager is displayed across Android.\n\n• Your chosen name now appears properly not only on the home screen launcher, but also in Android Settings → Apps, the Share menu, and all system app lists.",
                "From me",
                "This project is developed and maintained completely free of charge, on my own and in my spare time. I truly appreciate your understanding and patience whenever fixes or new ideas take a little extra time.\n\nIf you find a bug or want to suggest a feature, the best place is GitHub Issues: social media and chats get too many notifications, making it easy to miss messages. Thank you for using SBrowserX and helping make it better! 😊",
                "Got it, thanks",
                "↓ Scroll down to continue",
                "Closed issues",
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
