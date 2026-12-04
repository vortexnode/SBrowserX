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
                "★ Video Assistant Pro: прокачанный видеоплеер",
                "Я полностью прокачал встроенный полноэкранный видеоплеер Samsung Internet, добавив все инструменты, которых не хватало каждый день.\n\n• Расширенная скорость воспроизведения: теперь в окне выбора скорости доступны 11 шагов от 0.25x до 4.0x (0.25, 0.5, 0.75, 1.0x, 1.25, 1.5, 1.75, 2.0, 2.5, 3.0 и 4.0).\n\n• Удержание пальца для ускорения 2.0x: просто зажмите палец в любой свободной области полноэкранного плеера, чтобы мгновенно ускорить видео вдвое (как в YouTube). Как только отпустите палец, скорость плавно вернётся к прежней.\n\n• 4 новые быстрые кнопки на панели плеера: в альбомной ориентации прямо рядом со стандартными кнопками масштаба и скорости появились иконки «Скриншот кадра», «Повтор видео», «Таймер сна» и «Скачать видео». Все функции также продублированы в меню «три точки» (⋮) в любой ориентации экрана.",
                "Скачивание, внешний плеер, повтор, таймер и кадры",
                "• Скачивание видео и умная работа с потоками: кнопка «Скачать видео» сразу запускает загрузку прямого файла (встроенным или вашим внешним загрузчиком). Если сайт отдаёт потоковое видео (HLS/MSE), откроется аккуратное окно в стиле One UI с кнопками «Копировать» и «Поделиться», чтобы в одно касание отправить ссылку в 1DM+, Seal или YTDLnis.\n\n• Открыть во внешнем плеере: отправляйте прямое видео в MX Player, VLC или любой другой установленный плеер прямо из меню «три точки» (⋮), а для защищённых потоков быстро копируйте или передавайте ссылку в другое приложение.\n\n• Скриншот кадра: сохраняет чистый кадр видео в исходном качестве прямо в Галерею, без кнопок и элементов плеера поверх картинки.\n\n• Бесшовный повтор видео: зацикливает ролик на YouTube и обычных сайтах. Кнопка на панели подсвечивается, пока повтор активен, и автоматически сбрасывается при переходе к следующему видео.\n\n• Таймер сна: ставит видео на паузу через 5, 15, 30, 45, 60 минут или точно «По окончании видео». Активный таймер подсвечивается на панели, а оставшееся время видно в меню плеера.",
                "Настройки видео, жест 2x, плавный зум и интерфейс",
                "• Шаг перемотки двойным тапом: выбирайте удобный интервал 5, 10, 15 или 30 секунд. Переключать шаг можно прямо во время просмотра через меню «три точки» (⋮ → «Шаг двойного тапа») или в настройках браузера.\n\n• Где находятся новые настройки: откройте «Настройки → Полезные функции → Видео». Прямо под «Фоновым воспроизведением» появились тумблер «Удержание пальца для 2x скорости» и пункт «Шаг перемотки двойным тапом». Все выбранные параметры автоматически сохраняются в локальном и Google Drive бэкапе SBrowserX.\n\n• Полировка интерфейса плеера: добавлен мягкий верхний градиент для лучшей читаемости заголовка, а все новые диалоги поддерживают светлую и тёмную тему One UI и полностью переведены на 20 языков.\n\n• Плавный зум щипком и прокрутка: переработан механизм автопереноса текста при масштабировании (пересчёт теперь срабатывает мягко после завершения жеста, а не на каждом кадре), а также убраны лишние покадровые системные обращения в движке, вызывавшие микрофризы при прокрутке и зуме.\n\n• Компактная адресная панель: исправлена синхронизация видимой области после возврата из фона, переключения приложений и закрытия окна YouTube PiP, чтобы панель больше не пропадала и не обрезалась.",
                "От меня",
                "Проект разрабатывается и поддерживается полностью бесплатно, своими силами и в свободное время. Буду очень благодарен за понимание и терпение, если на исправления или новые идеи уходит чуть больше времени.\n\nЕсли вы нашли ошибку или хотите предложить новую функцию, лучше всего писать в Issues на GitHub: в соцсетях и чатах приходит слишком много уведомлений, поэтому там легко что-то упустить. Спасибо, что пользуетесь SBrowserX и помогаете делать его лучше! 😊",
                "Спасибо, всё понятно",
                "↓ Пролистайте список до конца",
                "Закрытые issues",
                "• #40: исправлена дёрганая анимация при масштабировании щипком и убраны микрофризы интерфейса во время прокрутки и зума.\n\n• #6: добавлена расширенная шкала скоростей воспроизведения от 0.25x до 4.0x и расширенные инструменты во встроенном видеоплеере.\n\n• #26: исправлено пропадание и обрезание компактной адресной панели после возврата из фона, переключения приложений и закрытия YouTube PiP.",
            };
            case "uk": return new String[] {
                "Що нового в SBrowserX",
                "★ Video Assistant Pro: прокачаний відеоплеєр",
                "Я повністю прокачав вбудований повноекранний відеоплеєр Samsung Internet, додавши всі інструменти, яких не вистачало щодня.\n\n• Розширена швидкість відтворення: тепер доступні 11 кроків від 0.25x до 4.0x (0.25, 0.5, 0.75, 1.0x, 1.25, 1.5, 1.75, 2.0, 2.5, 3.0 і 4.0).\n\n• Утримання пальця для 2.0x: затисніть палець у будь-якому вільному місці повноекранного плеєра, щоб миттєво прискорити відео вдвічі (як у YouTube). Щойно відпустите, швидкість повернеться до попередньої.\n\n• 4 нові швидкі кнопки на панелі плеєра: у ландшафтному режимі поруч зі стандартними кнопками з'явилися «Знімок кадру», «Повтор відео», «Таймер сну» і «Завантажити відео». Усе також продубльовано в меню «три крапки» (⋮).",
                "Завантаження, зовнішній плеєр, повтор, таймер і кадри",
                "• Завантаження відео і потоки: кнопка «Завантажити відео» одразу зберігає прямий файл, а для потокового відео (HLS/MSE) відкриває вікно One UI з кнопками «Копіювати» і «Поділитися» для 1DM+, Seal або YTDLnis.\n\n• Відкрити в зовнішньому плеєрі: передавайте відео в MX Player, VLC чи інший плеєр прямо з меню (⋮).\n\n• Знімок кадру: зберігає чистий кадр у Галерею в оригінальній якості без елементів інтерфейсу.\n\n• Безшовний повтор і таймер сну: зациклювання роликів на YouTube та HTML5-сайтах (автоскидання при зміні відео) і таймер на 5, 15, 30, 45, 60 хвилин або «Наприкінці відео».",
                "Налаштування відео, жест 2x і плавний зум",
                "• Крок перемотування подвійним тапом: обирайте 5, 10, 15 або 30 секунд у меню плеєра (⋮) або в налаштуваннях.\n\n• Де знайти налаштування: відкрийте «Налаштування → Корисні функції → Відео» (тумблер «Утримання для 2x швидкості» і «Крок перемотування подвійним тапом»). Усі параметри автоматично зберігаються у локальному і Google Drive бекапі.\n\n• Плавний зум щипком і прокрутка: автоперенесення тексту тепер спрацьовує м'яко після завершення жесту, а зайві покадрові системні виклики вимкнено, що прибирає мікрофризи під час зуму та скролу.\n\n• Компактна адресна панель: виправлено синхронізацію після повернення з фону, перемикання програм і закриття вікна YouTube PiP.",
                "Від мене",
                "Проєкт розробляється та підтримується повністю безкоштовно, власними силами й у вільний час. Буду дуже вдячний за розуміння і терпіння, якщо на виправлення чи нові ідеї йде трохи більше часу.\n\nЯкщо ви знайшли помилку або хочете запропонувати нову функцію, найкраще писати в Issues на GitHub: у соцмережах і чатах занадто багато сповіщень, тому там легко щось пропустити. Дякую, що користуєтеся SBrowserX і допомагаєте робити його кращим! 😊",
                "Дякую, все зрозуміло",
                "↓ Прогорніть список до кінця",
                "Закриті issues",
                "• #40: виправлено ривки анімації під час зуму щипком та прибрано мікрофризи інтерфейсу при прокрутці.\n\n• #6: додано розширену шкалу швидкостей відтворення від 0.25x до 4.0x та розширені інструменти відеоплеєра.\n\n• #26: виправлено зникнення компактної адресної панелі після повернення з фону, перемикання програм і закриття YouTube PiP.",
            };
            case "es": return new String[] {
                "Novedades en SBrowserX",
                "★ Video Assistant Pro: reproductor mejorado",
                "He mejorado por completo el reproductor de video a pantalla completa de Samsung Internet con las herramientas que faltaban.\n\n• Velocidades ampliadas: 11 pasos de 0.25x a 4.0x (0.25, 0.5, 0.75, 1.0x, 1.25, 1.5, 1.75, 2.0, 2.5, 3.0 y 4.0).\n\n• Mantener pulsado para 2.0x: mantén pulsado en pantalla completa para acelerar a 2.0x al instante (como en YouTube) y suelta para volver a la velocidad anterior.\n\n• 4 nuevos botones rápidos en horizontal: Capturar fotograma, Repetir video, Temporizador y Descargar video, todos también disponibles en el menú de tres puntos (⋮).",
                "Descargas, reproductor externo, repetición y temporizador",
                "• Descarga inteligente: descarga archivos directos o abre un diálogo One UI claro/oscuro para flujos HLS/MSE con botones Copiar y Compartir para 1DM+, Seal o YTDLnis.\n\n• Reproductor externo y captura de fotograma: abre videos en MX Player o VLC desde el menú (⋮) y guarda fotogramas limpios en la Galería.\n\n• Repetición continua y temporizador: bucle automático en YouTube y HTML5 (se reinicia al cambiar de video) y pausa en 5, 15, 30, 45, 60 min o al final del video.",
                "Ajustes de video y zoom fluido",
                "• Salto con doble toque: elige 5, 10, 15 o 30 segundos desde el menú (⋮) o en Ajustes → Funciones útiles → Videos, junto a Mantener para 2x. Todo se guarda automáticamente en copias locales y de Google Drive.\n\n• Interfaz pulida en 20 idiomas con degradado superior y diálogos One UI claro/oscuro.\n\n• Zoom pellizco y desplazamiento fluidos: el ajuste de texto ahora espera al final del gesto y se eliminaron microcortes al hacer zoom o scroll.\n\n• Barra compacta: corregida la visibilidad tras volver del segundo plano, cambiar de app o cerrar YouTube PiP.",
                "De mi parte",
                "Este proyecto se desarrolla y mantiene totalmente gratis, por mi cuenta y en mi tiempo libre. Agradezco mucho tu comprensión y paciencia cuando las correcciones o nuevas ideas toman un poco más de tiempo.\n\nSi encuentras un error o quieres sugerir una función, el mejor lugar es GitHub Issues. ¡Gracias por usar SBrowserX y ayudar a mejorarlo! 😊",
                "Entendido, gracias",
                "↓ Desplázate hasta el final",
                "Issues cerrados",
                "• #40: corregida la animación entrecortada al hacer zoom con pellizco y los microcortes al desplazarse.\n\n• #6: añadidas velocidades ampliadas de 0.25x a 4.0x y herramientas avanzadas del reproductor.\n\n• #26: corregida la barra compacta tras volver del segundo plano, cambiar de app o cerrar YouTube PiP.",
            };
            case "pt": return new String[] {
                "Novidades no SBrowserX",
                "★ Video Assistant Pro: player supercompleto",
                "Melhorei completamente o player de vídeo em tela cheia do Samsung Internet com os recursos que faltavam no dia a dia.\n\n• Velocidades ampliadas: 11 opções de 0.25x a 4.0x (0.25, 0.5, 0.75, 1.0x, 1.25, 1.5, 1.75, 2.0, 2.5, 3.0 e 4.0).\n\n• Segurar para 2.0x: pressione e segure no player em tela cheia para acelerar para 2.0x (como no YouTube) e solte para voltar à velocidade anterior.\n\n• 4 novos botões rápidos no modo paisagem: Capturar quadro, Repetir vídeo, Temporizador e Baixar vídeo, todos também no menu (⋮).",
                "Downloads, player externo, loop, temporizador e quadros",
                "• Download inteligente: baixa arquivos diretos ou abre um diálogo One UI claro/escuro para streams HLS/MSE com Copiar e Compartilhar para 1DM+, Seal ou YTDLnis.\n\n• Player externo e captura de quadro: abra vídeos no MX Player ou VLC pelo menu (⋮) e salve quadros limpos na Galeria.\n\n• Repetição contínua e temporizador: loop no YouTube e HTML5 (reseta ao trocar de vídeo) e pausa em 5, 15, 30, 45, 60 min ou no fim do vídeo.",
                "Configurações de vídeo e zoom suave",
                "• Passo do toque duplo: escolha 5, 10, 15 ou 30 segundos no menu (⋮) ou em Configurações → Recursos úteis → Vídeos, junto com Segurar para 2x. Tudo entra no backup local e do Google Drive.\n\n• Interface refinada nos 20 idiomas com gradiente superior e diálogos One UI claro/escuro.\n\n• Zoom de pinça e rolagem suaves: o reflow de texto agora roda após o fim do gesto e microengasgos ao rolar e dar zoom foram removidos.\n\n• Barra compacta: corrigida a visibilidade após voltar do segundo plano, trocar de app ou fechar o YouTube PiP.",
                "De mim",
                "Este projeto é desenvolvido e mantido totalmente de graça, por conta própria e no meu tempo livre. Agradeço muito pela compreensão e paciência quando correções ou novas ideias levam um pouco mais de tempo.\n\nSe encontrar um bug ou quiser sugerir algo, o melhor lugar é o GitHub Issues. Obrigado por usar o SBrowserX e ajudar a melhorá-lo! 😊",
                "Entendi, obrigado",
                "↓ Role até o final",
                "Issues fechados",
                "• #40: corrigida a animação travada no zoom de pinça e eliminados microengasgos ao rolar e aproximar.\n\n• #6: adicionadas velocidades de 0.25x a 4.0x e controles expandidos no player de vídeo.\n\n• #26: corrigida a barra compacta após voltar do segundo plano, trocar de app ou fechar YouTube PiP.",
            };
            case "de": return new String[] {
                "Neu in SBrowserX",
                "★ Video Assistant Pro: Verbesserter Videoplayer",
                "Ich habe den integrierten Vollbild-Videoplayer von Samsung Internet mit allen fehlenden Alltagsfunktionen aufgerüstet.\n\n• Erweiterte Wiedergabegeschwindigkeit: 11 Stufen von 0.25x bis 4.0x direkt in der Geschwindigkeitsauswahl.\n\n• Gedrückt halten für 2.0x: Im Vollbild gedrückt halten für sofortiges 2.0x-Tempo (wie bei YouTube), loslassen für das vorherige Tempo.\n\n• 4 neue Schnellbuttons im Querformat: Einzelbild speichern, Wiederholen, Sleep-Timer und Video herunterladen, alle auch im Drei-Punkte-Menü (⋮).",
                "Downloads, externer Player, Schleife, Timer & Einzelbilder",
                "• Intelligenter Video-Download: Lädt direkte Dateien oder zeigt bei HLS/MSE-Streams ein One UI Fenster (Hell/Dunkel) mit Kopieren und Teilen für 1DM+, Seal oder YTDLnis.\n\n• Externer Player & Einzelbild: Videos direkt in MX Player oder VLC öffnen und saubere Frames in die Galerie speichern.\n\n• Nahtlose Schleife & Sleep-Timer: Endlosschleife für YouTube und HTML5 (setzt sich beim Videowechsel zurück) sowie Pause nach 5, 15, 30, 45, 60 Min. oder am Videoende.",
                "Video-Einstellungen & flüssiger Zoom",
                "• Doppeltipp-Sprungweite: 5, 10, 15 oder 30 Sekunden direkt im Menü (⋮) oder unter Einstellungen → Nützliche Funktionen → Videos konfigurieren, inklusive Gedrückt halten für 2x. Alles wird im lokalen und Google-Drive-Backup gesichert.\n\n• Feinschliff in allen 20 Sprachen mit sanftem Verlauf oben und One UI Hell/Dunkel-Dialogen.\n\n• Flüssiges Pinch-to-Zoom & Scrollen: Textumbruch wartet nun bis zum Ende der Geste, und Mikroruckler beim Zoomen und Scrollen wurden beseitigt.\n\n• Kompakte Leiste: Sichtbarkeit nach Hintergrund, App-Wechsel und Schließen von YouTube PiP korrigiert.",
                "Von mir",
                "Dieses Projekt entwickle und pflege ich komplett kostenlos, allein und in meiner Freizeit. Vielen Dank für dein Verständnis und deine Geduld, wenn Korrekturen oder neue Ideen etwas mehr Zeit brauchen.\n\nWenn du einen Fehler findest oder eine Idee hast, melde sie am besten in GitHub Issues. Danke, dass du SBrowserX nutzt und besser machst! 😊",
                "Verstanden, danke",
                "↓ Bis zum Ende scrollen",
                "Geschlossene Issues",
                "• #40: Ruckelige Pinch-to-Zoom-Animation und Mikroruckler beim Scrollen und Zoomen behoben.\n\n• #6: Erweiterte Geschwindigkeiten von 0.25x bis 4.0x und neue Player-Werkzeuge hinzugefügt.\n\n• #26: Kompakte Leiste nach Hintergrund, App-Wechsel und Schließen von YouTube PiP behoben.",
            };
            case "fr": return new String[] {
                "Nouveautés de SBrowserX",
                "★ Video Assistant Pro : lecteur vidéo boosté",
                "J'ai entièrement enrichi le lecteur vidéo plein écran de Samsung Internet avec tous les outils essentiels.\n\n• Vitesses étendues : 11 paliers de 0.25x à 4.0x directement dans le sélecteur de vitesse.\n\n• Appui long pour 2.0x : maintenez le doigt en plein écran pour passer instantanément en 2.0x (comme sur YouTube), relâchez pour revenir à la vitesse précédente.\n\n• 4 nouveaux boutons rapides en paysage : Capturer une image, Répéter la vidéo, Minuteur de veille et Télécharger, tous aussi dans le menu (⋮).",
                "Téléchargements, lecteur externe, boucle, minuteur et captures",
                "• Téléchargement intelligent : enregistre les fichiers directs ou ouvre une fenêtre One UI clair/sombre pour les flux HLS/MSE avec Copier et Partager vers 1DM+, Seal ou YTDLnis.\n\n• Lecteur externe et capture d'image : ouvrez vos vidéos dans MX Player ou VLC depuis (⋮) et enregistrez des images nettes dans la Galerie.\n\n• Boucle fluide et minuteur : répétition YouTube et HTML5 (réinitialisée au changement de vidéo) et pause après 5, 15, 30, 45, 60 min ou en fin de vidéo.",
                "Réglages vidéo et zoom fluide",
                "• Avance par double appui : choisissez 5, 10, 15 ou 30 secondes depuis le menu (⋮) ou dans Paramètres → Fonctions utiles → Vidéos, avec l'option Maintenir pour 2x. Tout est inclus dans les sauvegardes locales et Google Drive.\n\n• Interface peaufinée dans les 20 langues avec dégradé supérieur et fenêtres One UI clair/sombre.\n\n• Zoom par pincement et défilement fluides : le réajustement du texte attend la fin du geste et les micro-saccades au zoom et au défilement ont été supprimées.\n\n• Barre compacte : visibilité corrigée après retour d'arrière-plan, changement d'app ou fermeture de YouTube PiP.",
                "De ma part",
                "Ce projet est développé et maintenu entièrement gratuitement, seul et sur mon temps libre. Merci infiniment pour votre compréhension et votre patience lorsque les correctifs ou nouvelles idées prennent un peu plus de temps.\n\nSi vous trouvez un bug ou souhaitez proposer une idée, le meilleur endroit reste GitHub Issues. Merci d'utiliser SBrowserX et de m'aider à l'améliorer ! 😊",
                "Compris, merci",
                "↓ Faites défiler jusqu'en bas",
                "Issues fermés",
                "• #40 : correction de l'animation saccadée du zoom par pincement et suppression des micro-ralentissements au défilement.\n\n• #6 : ajout des vitesses de 0.25x à 4.0x et des nouveaux outils du lecteur vidéo.\n\n• #26 : correction de la barre compacte après retour d'arrière-plan, changement d'app ou fermeture de YouTube PiP.",
            };
            case "it": return new String[] {
                "Novità in SBrowserX",
                "★ Video Assistant Pro: player potenziato",
                "Ho potenziato completamente il player video a schermo intero di Samsung Internet con tutti gli strumenti che mancavano.\n\n• Velocità estese: 11 livelli da 0.25x a 4.0x direttamente nel selettore del player.\n\n• Tieni premuto per 2.0x: premi e tieni sul video a schermo intero per accelerare a 2.0x (come su YouTube) e rilascia per tornare alla velocità precedente.\n\n• 4 nuovi pulsanti rapidi in orizzontale: Cattura fotogramma, Ripeti video, Timer spegnimento e Scarica video, tutti presenti anche nel menu (⋮).",
                "Download, player esterno, ripetizione, timer e fotogrammi",
                "• Download intelligente: scarica file diretti o apre una finestra One UI chiara/scura per stream HLS/MSE con Copia e Condividi verso 1DM+, Seal o YTDLnis.\n\n• Player esterno e cattura fotogramma: apri i video in MX Player o VLC dal menu (⋮) e salva fotogrammi puliti in Galleria.\n\n• Ripetizione continua e timer: loop su YouTube e HTML5 (si azzera cambiando video) e pausa dopo 5, 15, 30, 45, 60 min o a fine video.",
                "Impostazioni video e zoom fluido",
                "• Salto con doppio tocco: scegli 5, 10, 15 o 30 secondi dal menu (⋮) o in Impostazioni → Funzioni utili → Video, accanto a Tieni premuto per 2x. Tutto si salva nei backup locali e Google Drive.\n\n• Interfaccia rifinita in 20 lingue con gradiente superiore e dialoghi One UI chiari/scuri.\n\n• Zoom e scorrimento fluidi: il reflow del testo ora attende la fine del gesto e sono stati rimossi i micro-scatti durante zoom e scroll.\n\n• Barra compatta: corretta la visibilità dopo il background, il cambio app e la chiusura di YouTube PiP.",
                "Da parte mia",
                "Questo progetto è sviluppato e mantenuto completamente gratis, da solo e nel mio tempo libero. Grazie di cuore per la comprensione e la pazienza quando correzioni o nuove idee richiedono un po' più di tempo.\n\nSe trovi un bug o vuoi proporre una funzione, il posto migliore è GitHub Issues. Grazie per usare SBrowserX e aiutarmi a migliorarlo! 😊",
                "Capito, grazie",
                "↓ Scorri fino in fondo",
                "Issues chiusi",
                "• #40: corretta l'animazione a scatti dello zoom con pizzico ed eliminati i micro-rallentamenti nello scorrimento.\n\n• #6: aggiunte velocità da 0.25x a 4.0x e nuovi controlli nel player video.\n\n• #26: corretta la barra compatta dopo il background, il cambio app e la chiusura di YouTube PiP.",
            };
            case "pl": return new String[] {
                "Co nowego w SBrowserX",
                "★ Video Assistant Pro: ulepszony odtwarzacz wideo",
                "Rozbudowałem wbudowany pełnoekranowy odtwarzacz wideo Samsung Internet o wszystkie brakujące narzędzia.\n\n• Rozszerzone prędkości odtwarzania: 11 poziomów od 0.25x do 4.0x w oknie wyboru prędkości.\n\n• Przytrzymanie dla 2.0x: przytrzymaj palec na pełnym ekranie, aby przyspieszyć do 2.0x (jak na YouTube), a po puszczeniu wrócić do poprzedniej prędkości.\n\n• 4 nowe szybkie przyciski w poziomie: Zrzut klatki, Powtarzanie, Wyłącznik czasowy i Pobierz wideo, wszystkie także w menu (⋮).",
                "Pobieranie, zewnętrzny odtwarzacz, pętla i timer",
                "• Inteligentne pobieranie: zapisuje bezpośrednie pliki lub otwiera okno One UI (jasne/ciemne) dla strumieni HLS/MSE z przyciskami Kopiuj i Udostępnij dla 1DM+, Seal lub YTDLnis.\n\n• Zewnętrzny odtwarzacz i zrzut klatki: otwieraj filmy w MX Player lub VLC z menu (⋮) i zapisuj czyste klatki w Galerii.\n\n• Płynna pętla i wyłącznik czasowy: zapętlanie na YouTube i HTML5 (reset przy zmianie wideo) oraz pauza po 5, 15, 30, 45, 60 min lub po zakończeniu wideo.",
                "Ustawienia wideo i płynny zoom",
                "• Krok przewijania podwójnym stuknięciem: wybierz 5, 10, 15 lub 30 sekund w menu (⋮) albo w Ustawienia → Przydatne funkcje → Wideo, obok opcji Przytrzymaj dla 2x. Wszystko trafia do kopii lokalnej i Google Drive.\n\n• Dopracowany interfejs w 20 językach z górnym gradientem i oknami One UI.\n\n• Płynne przybliżanie i przewijanie: zawijanie tekstu działa po zakończeniu gestu, a mikroprzycięcia przy zoomie i przewijaniu zostały usunięte.\n\n• Kompaktowy pasek: naprawiono widoczność po powrocie z tła, przełączaniu aplikacji i zamknięciu YouTube PiP.",
                "Ode mnie",
                "Projekt rozwijam i utrzymuję całkowicie za darmo, samodzielnie i w wolnym czasie. Bardzo dziękuję za wyrozumiałość i cierpliwość, gdy poprawki lub nowe pomysły wymagają nieco więcej czasu.\n\nJeśli znajdziesz błąd lub chcesz zaproponować funkcję, najlepiej napisz w GitHub Issues. Dziękuję za korzystanie z SBrowserX! 😊",
                "Rozumiem, dzięki",
                "↓ Przewiń do końca",
                "Zamknięte issues",
                "• #40: naprawiono szarpaną animację przybliżania palcami i usunięto mikroprzycięcia podczas przewijania.\n\n• #6: dodano rozszerzone prędkości od 0.25x do 4.0x i rozbudowane narzędzia odtwarzacza.\n\n• #26: naprawiono kompaktowy pasek po powrocie z tła, przełączaniu aplikacji i zamknięciu YouTube PiP.",
            };
            case "tr": return new String[] {
                "SBrowserX Yenilikleri",
                "★ Video Assistant Pro: Gelişmiş Video Oynatıcı",
                "Samsung Internet'in tam ekran video oynatıcısını günlük kullanımda eksik olan tüm araçlarla yeniledim.\n\n• Genişletilmiş oynatma hızları: hız menüsünde 0.25x ile 4.0x arasında 11 kademe.\n\n• 2.0x için basılı tutma: tam ekranda parmağını basılı tutarak anında 2.0x hıza geç (YouTube gibi), bıraktığında önceki hıza dön.\n\n• Yatay modda 4 yeni hızlı düğme: Kare yakala, Videoyu tekrarla, Uyku zamanlayıcısı ve Videoyu indir; hepsi üç nokta (⋮) menüsünde de var.",
                "İndirme, harici oynatıcı, tekrar, zamanlayıcı ve kareler",
                "• Akıllı video indirme: doğrudan dosyaları indirir; HLS/MSE akışlarında 1DM+, Seal veya YTDLnis için Kopyala ve Paylaş düğmeli One UI penceresi açar.\n\n• Harici oynatıcı ve kare yakalama: videoları (⋮) menüsünden MX Player veya VLC ile aç, temiz kareleri Galeriye kaydet.\n\n• Kesintisiz tekrar ve uyku zamanlayıcısı: YouTube ve HTML5 döngüsü (video değişince sıfırlanır) ve 5, 15, 30, 45, 60 dk veya video sonunda duraklatma.",
                "Video ayarları ve akıcı yakınlaştırma",
                "• Çift dokunma sarma adımı: menüden (⋮) veya Ayarlar → Yararlı özellikler → Videolar altından 5, 10, 15 veya 30 saniye seç, 2x basılı tutma ayarıyla birlikte yerel ve Google Drive yedeğine otomatik dahil edilir.\n\n• 20 dilde eksiksiz çeviri, üst gradyan ve açık/koyu One UI pencereleri.\n\n• Akıcı yakınlaştırma ve kaydırma: metin yeniden akışı artık hareket bittikten sonra çalışır, kaydırma ve yakınlaştırmadaki mikro takılmalar giderildi.\n\n• Kompakt çubuk: arka plandan dönüş, uygulama geçişi ve YouTube PiP kapanması sonrası görünürlük düzeltildi.",
                "Benden",
                "Bu projeyi tamamen ücretsiz, tek başıma ve boş zamanlarımda geliştirip sürdürüyorum. Düzeltmeler veya yeni fikirler biraz zaman aldığında gösterdiğiniz anlayış ve sabır için çok teşekkür ederim.\n\nBir hata bulursan veya önerin varsa en iyi yer GitHub Issues. SBrowserX'i kullandığın ve geliştirmeme yardım ettiğin için teşekkürler! 😊",
                "Anladım, teşekkürler",
                "↓ Devam etmek için aşağı kaydırın",
                "Kapatılan issues",
                "• #40: sıkıştırarak yakınlaştırmadaki takılma ve kaydırma sırasındaki mikro donmalar giderildi.\n\n• #6: 0.25x - 4.0x oynatma hızları ve gelişmiş video oynatıcı araçları eklendi.\n\n• #26: arka plandan dönüş, uygulama geçişi ve YouTube PiP sonrası kompakt çubuk sorunu düzeltildi.",
            };
            case "ar": return new String[] {
                "الجديد في SBrowserX",
                "★ Video Assistant Pro: مشغل فيديو مطور",
                "قمت بتطوير مشغل الفيديو المدمج بملء الشاشة في Samsung Internet بجميع الأدوات اليومية المهمة.\n\n• سرعات تشغيل موسعة: 11 خياراً من 0.25x إلى 4.0x مباشرة من قائمة السرعة.\n\n• الضغط المطول لسرعة 2.0x: اضغط مع الاستمرار في وضع ملء الشاشة للتسريع الفوري إلى 2.0x مثل يوتيوب، وعند الإفلات تعود السرعة السابقة.\n\n• 4 أزرار سريعة جديدة في الوضع الأفقي: التقاط إطار، تكرار الفيديو، مؤقت النوم، وتنزيل الفيديو، وكلها متوفرة أيضاً في قائمة النقاط الثلاث (⋮).",
                "التنزيل والمشغل الخارجي والتكرار ومؤقت النوم",
                "• تنزيل ذكي للفيديو: تنزيل مباشر للملفات، وللبث (HLS/MSE) تظهر نافذة One UI فاتحة/داكنة مع أزرار نسخ ومشاركة إلى 1DM+ أو Seal أو YTDLnis.\n\n• المشغل الخارجي والتقاط الإطار: افتح الفيديو في MX Player أو VLC من القائمة (⋮) واحفظ لقطة نقية في المعرض.\n\n• تكرار سلس ومؤقت نوم: تكرار على يوتيوب ومواقع HTML5 ومؤقت لمدة 5 أو 15 أو 30 أو 45 أو 60 دقيقة أو عند نهاية الفيديو.",
                "إعدادات الفيديو وسلاسة التكبير",
                "• خطوة التقديم بالنقر المزدوج: اختر 5 أو 10 أو 15 أو 30 ثانية من القائمة (⋮) أو من الإعدادات → الميزات المفيدة → الفيديوهات مع خيار الضغط لسرعة 2x وحفظ تلقائي في النسخ الاحتياطي المحلي وGoogle Drive.\n\n• ترجمة كاملة إلى 20 لغة وتكبير وتمرير سلسان بعد إزالة التقطيع أثناء التكبير باللمس.\n\n• الشريط المضغوط: إصلاح اختفاء الشريط بعد العودة من الخلفية أو تبديل التطبيقات أو إغلاق نافذة YouTube PiP.",
                "مني",
                "أطور هذا المشروع وأدعمه مجاناً بالكامل بمجهودي الشخصي وفي وقت فراغي. أقدر جداً تفهمكم وصبركم عندما تستغرق الإصلاحات أو الأفكار الجديدة وقتاً إضافياً.\n\nإذا وجدت مشكلة أو لديك اقتراح، فأفضل مكان هو GitHub Issues. شكراً لاستخدامك SBrowserX ومساعدتك في تحسينه! 😊",
                "حسناً، شكراً",
                "↓ مرر للأسفل للمتابعة",
                "Issues المغلقة",
                "• #40: إصلاح تقطع حركة التكبير باللمس وإزالة التباطؤ أثناء التمرير.\n\n• #6: إضافة سرعات التشغيل من 0.25x إلى 4.0x وأدوات المشغل المتقدمة.\n\n• #26: إصلاح اختفاء الشريط المضغوط بعد العودة من الخلفية أو إغلاق YouTube PiP.",
            };
            case "fa": return new String[] {
                "تغییرات جدید SBrowserX",
                "★ Video Assistant Pro: پخش کننده ویدیوی پیشرفته",
                "پخش کننده تمام صفحه Samsung Internet را به طور کامل با تمام ابزارهای کاربردی ارتقا دادم.\n\n• سرعت های پخش گسترده: 11 سطح از 0.25x تا 4.0x در منوی سرعت.\n\n• نگه داشتن انگشت برای سرعت 2.0x: در حالت تمام صفحه انگشت را نگه دارید تا سرعت 2.0x شود (مانند یوتیوب) و با رها کردن به حالت قبل برگردد.\n\n• 4 دکمه سریع جدید در حالت افقی: ثبت فریم، تکرار ویدیو، تایمر خواب و دانلود ویدیو، همگی در منوی سه نقطه (⋮) نیز در دسترس هستند.",
                "دانلود، پخش کننده خارجی، تکرار و تایمر خواب",
                "• دانلود هوشمند: دانلود مستقیم یا نمایش پنجره One UI روشن/تاریک برای استریم های HLS/MSE با دکمه های کپی و اشتراک گذاری برای 1DM+، Seal یا YTDLnis.\n\n• پخش کننده خارجی و ثبت فریم: باز کردن ویدیو در MX Player یا VLC از منوی (⋮) و ذخیره فریم تمیز در گالری.\n\n• تکرار پیوسته و تایمر خواب: تکرار در یوتیوب و HTML5 و توقف خودکار پس از 5، 15، 30، 45، 60 دقیقه یا پایان ویدیو.",
                "تنظیمات ویدیو و زوم روان",
                "• گام جلو و عقب با دو بار ضربه: انتخاب 5، 10، 15 یا 30 ثانیه از منوی (⋮) یا تنظیمات → ویژگی های مفید → ویدیوها همراه با ذخیره خودکار در پشتیبان محلی و Google Drive.\n\n• زوم دو انگشتی و اسکرول روان: رفع لگ و پرش هنگام بزرگنمایی و اسکرول با پشتیبانی کامل از 20 زبان.\n\n• نوار فشرده: رفع ناپدید شدن نوار پس از بازگشت از پس زمینه، جابه جایی برنامه ها و بستن YouTube PiP.",
                "از طرف من",
                "این پروژه را کاملاً رایگان، به تنهایی و در وقت آزادم توسعه می دهم. از درک و صبوری شما وقتی رفع خطاها یا ایده های جدید کمی بیشتر زمان می برد صمیمانه سپاسگزارم.\n\nبرای گزارش خطا یا پیشنهاد، بهترین جا GitHub Issues است. ممنون که از SBrowserX استفاده می کنید! 😊",
                "متوجه شدم، ممنون",
                "↓ برای ادامه به پایین بروید",
                "Issues بسته شده",
                "• #40: رفع پرش انیمیشن هنگام زوم دو انگشتی و حذف لگ های ریز در اسکرول.\n\n• #6: افزودن سرعت های 0.25x تا 4.0x و ابزارهای پیشرفته پخش کننده ویدیو.\n\n• #26: رفع مشکل نوار فشرده پس از بازگشت از پس زمینه و بستن YouTube PiP.",
            };
            case "hi": return new String[] {
                "SBrowserX में नया क्या है",
                "★ Video Assistant Pro: बेहतर वीडियो प्लेयर",
                "मैंने Samsung Internet के फुलस्क्रीन वीडियो प्लेयर को सभी जरूरी रोजमर्रा के टूल्स के साथ अपग्रेड किया है।\n\n• विस्तृत प्लेबैक स्पीड: अब स्पीड पिकर में 0.25x से 4.0x तक 11 विकल्प उपलब्ध हैं।\n\n• 2.0x के लिए दबाकर रखें: फुलस्क्रीन वीडियो पर उंगली दबाकर तुरंत 2.0x स्पीड पाएं (YouTube की तरह), छोड़ते ही पुरानी स्पीड वापस आ जाएगी।\n\n• लैंडस्केप में 4 नए क्विक बटन: फ्रेम कैप्चर, लूप वीडियो, स्लीप टाइमर और डाउनलोड वीडियो, सभी 3-डॉट (⋮) मेन्यू में भी हैं।",
                "डाउनलोड, एक्सटर्नल प्लेयर, लूप और स्लीप टाइमर",
                "• स्मार्ट वीडियो डाउनलोड: डायरेक्ट फाइल सीधे डाउनलोड होती है, और HLS/MSE स्ट्रीम के लिए 1DM+, Seal या YTDLnis हेतु One UI लाइट/डार्क डायलॉग खुलता है।\n\n• एक्सटर्नल प्लेयर व फ्रेम कैप्चर: मेन्यू (⋮) से MX Player/VLC में खोलें और साफ फ्रेम गैलरी में सेव करें।\n\n• सीमलेस लूप और स्लीप टाइमर: YouTube/HTML5 लूप और 5, 15, 30, 45, 60 मिनट या वीडियो के अंत में पॉज।",
                "वीडियो सेटिंग्स और स्मूद जूम",
                "• डबल-टैप सीक स्टेप: मेन्यू (⋮) या सेटिंग्स → उपयोगी सुविधाएं → वीडियो से 5, 10, 15 या 30 सेकंड चुनें, जो लोकल और Google Drive बैकअप में सेव होते हैं।\n\n• स्मूद पिंच-टू-जूम और स्क्रॉलिंग: जूम और स्क्रॉल के दौरान होने वाले माइक्रो-लैग हटा दिए गए हैं, और सभी 20 भाषाओं में पूरा अनुवाद शामिल है।\n\n• कॉम्पैक्ट बार: बैकग्राउंड से लौटने, ऐप बदलने और YouTube PiP बंद करने के बाद बार गायब होने की समस्या ठीक की गई।",
                "मेरी तरफ से",
                "मैं यह प्रोजेक्ट पूरी तरह मुफ्त, अकेले और अपने खाली समय में बनाता व संभालता हूं। सुधार या नए फीचर्स में थोड़ा समय लगने पर आपकी समझदारी और धैर्य के लिए दिल से धन्यवाद।\n\nबग या सुझाव के लिए सबसे अच्छी जगह GitHub Issues है। SBrowserX इस्तेमाल करने के लिए धन्यवाद! 😊",
                "समझ गया, धन्यवाद",
                "↓ आगे बढ़ने के लिए नीचे स्क्रॉल करें",
                "बंद किए गए issues",
                "• #40: पिंच-टू-जूम के झटके और स्क्रॉलिंग के माइक्रो-लैग ठीक किए गए।\n\n• #6: 0.25x से 4.0x तक प्लेबैक स्पीड और उन्नत वीडियो प्लेयर टूल्स जोड़े गए।\n\n• #26: बैकग्राउंड से लौटने और YouTube PiP बंद करने के बाद कॉम्पैक्ट बार की समस्या ठीक की गई।",
            };
            case "zh": return new String[] {
                "SBrowserX 更新日志",
                "★ Video Assistant Pro：全面增强的视频播放器",
                "我全面升级了 Samsung Internet 内置全屏视频播放器，补齐了日常所需的所有功能。\n\n• 扩展播放倍速：速度面板现支持 0.25x 到 4.0x 共 11 档速度。\n\n• 长按 2.0x 倍速：在全屏播放器中长按画面即可瞬间 2.0x 加速（与 YouTube 一致），松手即恢复原速。\n\n• 横屏新增 4 个快捷按钮：截帧保存、循环播放、睡眠定时器和下载视频，所有功能也可在右上角三点菜单 (⋮) 中使用。",
                "下载、外部播放器、循环、定时与截帧",
                "• 智能视频下载：直链视频可直接下载；遇到 HLS/MSE 流媒体时弹出 One UI 浅色/深色对话框，一键复制或分享到 1DM+、Seal 或 YTDLnis。\n\n• 外部播放器与截帧：从三点菜单 (⋮) 直接调用 MX Player 或 VLC，并将纯净视频帧保存到相册。\n\n• 无缝循环与睡眠定时：支持 YouTube 与 HTML5 自动循环（切换视频自动重置），定时支持 5/15/30/45/60 分钟或播完当前视频。",
                "视频设置与流畅缩放",
                "• 自定义双击快进/快退步长：可在三点菜单 (⋮) 或 设置 → 实用功能 → 视频 中选择 5/10/15/30 秒，并可开关长按 2x。所有设置自动纳入本地与 Google Drive 备份。\n\n• 界面打磨与 20 种语言完整本地化，顶部新增柔和渐变提升标题可读性。\n\n• 流畅双指缩放与滚动：文本重排改为手势结束后触发，并移除了导致缩放与滚动微卡顿的逐帧系统调用。\n\n• 紧凑地址栏：修复从后台返回、切换应用及关闭 YouTube 画中画后地址栏消失或裁切的问题。",
                "来自作者",
                "本项目由我利用业余时间独立且完全免费地开发和维护。当修复问题或实现新想法需要多一点时间时，非常感谢大家的理解与耐心等待。\n\n如发现问题或有功能建议，欢迎在 GitHub Issues 提交。感谢使用 SBrowserX 并帮助它变得更好！😊",
                "知道了，谢谢",
                "↓ 请向下滚动到底部",
                "已关闭的 issues",
                "• #40：修复双指缩放动画卡顿，消除滚动与缩放时的界面微卡顿。\n\n• #6：新增 0.25x 至 4.0x 扩展倍速与增强的视频播放器工具。\n\n• #26：修复后台返回、切换应用及关闭 YouTube PiP 后紧凑地址栏消失的问题。",
            };
            case "ja": return new String[] {
                "SBrowserX の新機能",
                "★ Video Assistant Pro：進化した動画プレーヤー",
                "Samsung Internet の全画面動画プレーヤーを全面強化し、日常で欲しかった機能をすべて追加しました。\n\n• 再生速度の拡張：0.25x から 4.0x まで 11 段階の速度をプレーヤー内で直接選択できます。\n\n• 長押しで 2.0x 再生：全画面動画で画面を長押しすると即座に 2.0x になり、指を離すと元の速度に戻ります。\n\n• 横画面に 4 つのクイックボタンを追加：フレーム保存、リピート再生、スリープタイマー、動画ダウンロードを配置。すべて三点メニュー (⋮) からも利用できます。",
                "ダウンロード、外部プレーヤー、ループ、タイマー、静止画保存",
                "• スマート動画ダウンロード：直接リンクはその場で保存、HLS/MSE ストリームでは 1DM+ / Seal / YTDLnis へ送れる One UI ライト/ダークダイアログを表示します。\n\n• 外部プレーヤー＆フレーム保存：(⋮) メニューから MX Player や VLC で開いたり、UI なしの綺麗なフレームをギャラリーに保存できます。\n\n• シームレスリピート＆スリープタイマー：YouTube / HTML5 のループ再生（動画切替で自動解除）と 5/15/30/45/60 分または動画終了時の一時停止に対応。",
                "動画設定と滑らかなピンチズーム",
                "• ダブルタップシーク幅：5/10/15/30 秒を (⋮) メニューまたは 設定 → 便利な機能 → 動画 から変更可能。長押し 2x 設定とあわせてローカルおよび Google Drive バックアップに自動保存されます。\n\n• 20 言語完全対応、上部グラデーションによる視認性向上、One UI ライト/ダークダイアログ対応。\n\n• 滑らかなピンチズームとスクロール：テキスト折り返しをジェスチャー終了後に遅延させ、ズームやスクロール時の細かな引っかかりを解消しました。\n\n• コンパクトバー：バックグラウンド復帰、アプリ切替、YouTube PiP 終了後にバーが消える問題を修正しました。",
                "作者より",
                "このプロジェクトは空き時間を使い、個人で完全無料にて開発・維持しています。修正や新機能に少し時間がかかることもありますが、ご理解と温かいお待ちに心から感謝します。\n\n不具合報告や機能提案は GitHub Issues へお寄せください。SBrowserX をお使いいただきありがとうございます！😊",
                "わかりました",
                "↓ 下までスクロールしてください",
                "解決済みの issues",
                "• #40：ピンチズーム時のカクつきとスクロール時の微細な引っかかりを修正しました。\n\n• #6：0.25x〜4.0x の拡張再生速度と強化された動画プレーヤー機能を追加しました。\n\n• #26：バックグラウンド復帰・アプリ切替・YouTube PiP 終了後のコンパクトバー不具合を修正しました。",
            };
            case "ko": return new String[] {
                "SBrowserX 새로운 기능",
                "★ Video Assistant Pro: 업그레이드된 동영상 플레이어",
                "Samsung Internet 전체 화면 동영상 플레이어에 일상에서 필요했던 핵심 기능을 모두 추가했습니다.\n\n• 확장된 재생 속도: 0.25x부터 4.0x까지 11단계 속도를 플레이어에서 바로 선택할 수 있습니다.\n\n• 길게 눌러 2.0x 배속: 전체 화면에서 화면을 길게 누르면 즉시 2.0x로 재생되고(유튜브와 동일), 손을 떼면 원래 속도로 돌아옵니다.\n\n• 가로 모드 빠른 버튼 4개 추가: 프레임 캡처, 반복 재생, 취침 타이머, 동영상 다운로드 버튼이 추가되었으며 점 3개 메뉴(⋮)에서도 모두 사용할 수 있습니다.",
                "다운로드, 외부 플레이어, 반복, 취침 타이머 및 프레임 저장",
                "• 스마트 동영상 다운로드: 직접 파일은 즉시 다운로드하며, HLS/MSE 스트림은 1DM+, Seal, YTDLnis로 보낼 수 있는 One UI 라이트/다크 대화상자를 표시합니다.\n\n• 외부 플레이어 및 프레임 캡처: 메뉴(⋮)에서 MX Player나 VLC로 열거나 깔끔한 원본 프레임을 갤러리에 저장할 수 있습니다.\n\n• 끊김 없는 반복 및 취침 타이머: YouTube 및 HTML5 반복(영상 변경 시 자동 해제)과 5/15/30/45/60분 또는 영상 종료 시 일시정지를 지원합니다.",
                "동영상 설정 및 부드러운 핀치 줌",
                "• 두 번 탭 이동 간격: 메뉴(⋮) 또는 설정 → 유용한 기능 → 동영상에서 5/10/15/30초를 선택하고 길게 눌러 2x 옵션을 켜고 끌 수 있습니다. 모든 설정은 로컬 및 Google Drive 백업에 자동 포함됩니다.\n\n• 20개 언어 완벽 지원 및 상단 그라데이션 UI 다듬기.\n\n• 부드러운 핀치 줌 및 스크롤: 텍스트 줄바꿈이 제스처 완료 후 실행되도록 개선하고 줌/스크롤 미세 끊김을 제거했습니다.\n\n• 컴팩트 바: 백그라운드 복귀, 앱 전환 및 YouTube PiP 종료 후 바가 사라지거나 잘리는 문제를 수정했습니다.",
                "개발자 한마디",
                "이 프로젝트는 여가 시간에 혼자서 완전 무료로 개발하고 유지하고 있습니다. 수정이나 새 아이디어에 시간이 조금 더 걸리더라도 너그러이 이해하고 기다려 주셔서 진심으로 감사합니다.\n\n버그 제보나 기능 제안은 GitHub Issues에 남겨 주세요. SBrowserX를 사용해 주셔서 감사합니다! 😊",
                "확인했습니다",
                "↓ 끝까지 아래로 스크롤하세요",
                "해결된 issues",
                "• #40: 핀치 줌 시 끊김 현상과 스크롤 미세 버벅임을 수정했습니다.\n\n• #6: 0.25x~4.0x 확장 재생 속도와 강화된 동영상 플레이어 도구를 추가했습니다.\n\n• #26: 백그라운드 복귀, 앱 전환 및 YouTube PiP 종료 후 컴팩트 바 문제를 수정했습니다.",
            };
            case "id": return new String[] {
                "Yang Baru di SBrowserX",
                "★ Video Assistant Pro: Pemutar Video Lebih Canggih",
                "Saya meningkatkan pemutar video layar penuh Samsung Internet secara menyeluruh dengan semua kontrol yang dibutuhkan.\n\n• Kecepatan putar diperluas: 11 pilihan dari 0.25x hingga 4.0x langsung di pemilih kecepatan.\n\n• Tahan untuk 2.0x: tekan dan tahan di layar penuh untuk mempercepat ke 2.0x (seperti YouTube), lepaskan untuk kembali ke kecepatan semula.\n\n• 4 tombol cepat baru di mode lanskap: Tangkap frame, Ulangi video, Timer tidur, dan Unduh video, semuanya juga tersedia di menu titik tiga (⋮).",
                "Unduhan, Pemutar Eksternal, Ulangi, Timer & Frame",
                "• Unduh video cerdas: unduh file langsung atau buka dialog One UI terang/gelap untuk stream HLS/MSE dengan tombol Salin dan Bagikan ke 1DM+, Seal, atau YTDLnis.\n\n• Pemutar eksternal & tangkap frame: buka video di MX Player atau VLC dari menu (⋮) dan simpan frame bersih ke Galeri.\n\n• Ulangi mulus & timer tidur: loop YouTube dan HTML5 (reset otomatis saat ganti video) serta jeda dalam 5, 15, 30, 45, 60 menit atau di akhir video.",
                "Pengaturan Video & Zoom Lebih Halus",
                "• Langkah ketuk ganda: pilih 5, 10, 15, atau 30 detik dari menu (⋮) atau Pengaturan → Fitur lanjutan → Video bersama opsi Tahan untuk 2x. Semua tersimpan otomatis di cadangan lokal dan Google Drive.\n\n• Zoom cubit dan gulir halus: reflow teks kini menunggu gestur selesai dan micro-stutter saat zoom maupun scroll telah dihilangkan, lengkap dalam 20 bahasa.\n\n• Bilah ringkas: memperbaiki bilah yang hilang atau terpotong setelah kembali dari latar belakang, ganti aplikasi, dan menutup YouTube PiP.",
                "Dari saya",
                "Proyek ini saya kembangkan dan rawat sepenuhnya gratis, sendiri, dan di waktu luang. Terima kasih banyak atas pengertian dan kesabarannya jika perbaikan atau ide baru butuh sedikit waktu lebih.\n\nJika menemukan bug atau punya saran, tempat terbaik adalah GitHub Issues. Terima kasih telah menggunakan SBrowserX! 😊",
                "Mengerti, terima kasih",
                "↓ Gulir ke bawah untuk melanjutkan",
                "Issues yang ditutup",
                "• #40: memperbaiki animasi zoom cubit yang patah-patah dan micro-stutter saat menggulir.\n\n• #6: menambahkan kecepatan 0.25x hingga 4.0x dan alat pemutar video yang diperluas.\n\n• #26: memperbaiki bilah ringkas setelah kembali dari latar belakang, ganti aplikasi, dan menutup YouTube PiP.",
            };
            case "vi": return new String[] {
                "Có gì mới trong SBrowserX",
                "★ Video Assistant Pro: Trình phát video nâng cấp toàn diện",
                "Tôi đã nâng cấp toàn diện trình phát video toàn màn hình của Samsung Internet với đầy đủ công cụ tiện ích hàng ngày.\n\n• Tốc độ phát mở rộng: 11 mức từ 0.25x đến 4.0x ngay trong bảng chọn tốc độ.\n\n• Nhấn giữ để tăng tốc 2.0x: nhấn giữ trên màn hình toàn phần để tăng tốc 2.0x tức thì (như YouTube), thả tay để quay lại tốc độ trước đó.\n\n• 4 nút nhanh mới ở chế độ ngang: Chụp khung hình, Lặp lại video, Hẹn giờ ngủ và Tải video; tất cả cũng có trong menu ba chấm (⋮).",
                "Tải xuống, trình phát ngoài, lặp lại, hẹn giờ và chụp khung hình",
                "• Tải video thông minh: tải trực tiếp tệp video hoặc mở hộp thoại One UI sáng/tối cho luồng HLS/MSE với nút Sao chép và Chia sẻ sang 1DM+, Seal hoặc YTDLnis.\n\n• Trình phát ngoài & chụp khung hình: mở video bằng MX Player hoặc VLC từ menu (⋮) và lưu khung hình sắc nét vào Thư viện.\n\n• Lặp lại mượt mà & hẹn giờ ngủ: lặp trên YouTube và HTML5 (tự đặt lại khi đổi video) và tạm dừng sau 5, 15, 30, 45, 60 phút hoặc khi hết video.",
                "Cài đặt video và thu phóng mượt mà",
                "• Bước tua chạm đúp: chọn 5, 10, 15 hoặc 30 giây từ menu (⋮) hoặc Cài đặt → Tính năng hữu ích → Video, cùng tùy chọn Nhấn giữ 2x. Mọi thiết lập tự động lưu vào bản sao lưu cục bộ và Google Drive.\n\n• Thu phóng chụm ngón và cuộn mượt mà: ngắt dòng văn bản chạy sau khi kết thúc cử chỉ và đã loại bỏ hiện tượng khựng nhẹ khi cuộn/zoom, hỗ trợ đầy đủ 20 ngôn ngữ.\n\n• Thanh gọn: sửa lỗi mất hoặc bị cắt thanh địa chỉ sau khi quay lại từ nền, chuyển ứng dụng và đóng YouTube PiP.",
                "Từ tôi",
                "Dự án này được tôi phát triển và duy trì hoàn toàn miễn phí, một mình và trong thời gian rảnh. Cảm ơn bạn rất nhiều vì sự thông cảm và kiên nhẫn khi các bản sửa lỗi hoặc ý tưởng mới cần thêm chút thời gian.\n\nNếu bạn gặp lỗi hoặc muốn góp ý, nơi tốt nhất là GitHub Issues. Cảm ơn bạn đã dùng SBrowserX! 😊",
                "Đã hiểu, cảm ơn",
                "↓ Cuộn xuống cuối để tiếp tục",
                "Issues đã đóng",
                "• #40: sửa lỗi giật khi thu phóng chụm ngón và loại bỏ khựng nhẹ khi cuộn.\n\n• #6: thêm dải tốc độ phát từ 0.25x đến 4.0x và bộ công cụ trình phát video mở rộng.\n\n• #26: sửa lỗi thanh địa chỉ gọn sau khi quay lại từ nền, chuyển ứng dụng và đóng YouTube PiP.",
            };
            case "nl": return new String[] {
                "Nieuw in SBrowserX",
                "★ Video Assistant Pro: vernieuwde videospeler",
                "Ik heb de ingebouwde volledig-scherm videospeler van Samsung Internet grondig uitgebreid met alle dagelijkse hulpmiddelen.\n\n• Uitgebreide afspeelsnelheden: 11 stappen van 0.25x tot 4.0x direct in het snelheidsmenu.\n\n• Ingedrukt houden voor 2.0x: houd je vinger op een video in volledig scherm voor direct 2.0x (zoals op YouTube) en laat los voor de vorige snelheid.\n\n• 4 nieuwe snelle knoppen in liggende stand: Frame opslaan, Herhalen, Slaaptimer en Video downloaden, allemaal ook in het driepuntsmenu (⋮).",
                "Downloaden, externe speler, herhalen, timer en frames",
                "• Slim video downloaden: downloadt directe bestanden of opent voor HLS/MSE-streams een One UI licht/donker venster met Kopiëren en Delen naar 1DM+, Seal of YTDLnis.\n\n• Externe speler & frame opslaan: open video's in MX Player of VLC via (⋮) en sla schone frames op in de Galerij.\n\n• Naadloos herhalen & slaaptimer: herhalen op YouTube en HTML5 (reset automatisch bij een andere video) en pauzeren na 5, 15, 30, 45, 60 min of aan het einde van de video.",
                "Video-instellingen en vloeiend zoomen",
                "• Dubbeltik-stap: kies 5, 10, 15 of 30 seconden via het menu (⋮) of Instellingen → Handige functies → Video's, naast Ingedrukt houden voor 2x. Alles wordt automatisch meegeback-upt lokaal en naar Google Drive.\n\n• Vloeiend knijp-zoomen en scrollen: tekstherindeling wacht nu tot het gebaar klaar is en micro-haperingen bij zoomen en scrollen zijn verdwenen, volledig in 20 talen.\n\n• Compacte balk: zichtbaarheid hersteld na achtergrond, wisselen van app en sluiten van YouTube PiP.",
                "Van mij",
                "Dit project ontwikkel en onderhoud ik volledig gratis, alleen en in mijn vrije tijd. Heel erg bedankt voor je begrip en geduld wanneer fixes of nieuwe ideeën iets meer tijd kosten.\n\nAls je een fout vindt of een idee hebt, is GitHub Issues de beste plek. Bedankt voor het gebruiken van SBrowserX! 😊",
                "Begrepen, bedankt",
                "↓ Scroll omlaag om door te gaan",
                "Gesloten issues",
                "• #40: schokkerige zoom-animatie en micro-haperingen bij scrollen en zoomen verholpen.\n\n• #6: afspeelsnelheden van 0.25x tot 4.0x en uitgebreide videospeler-tools toegevoegd.\n\n• #26: compacte balk na achtergrond, app-wissel en sluiten van YouTube PiP hersteld.",
            };
            case "sw": return new String[] {
                "Mapya katika SBrowserX",
                "★ Video Assistant Pro: Kicheza video kilichoboreshwa",
                "Nimeboresha kikamilifu kicheza video cha skrini nzima cha Samsung Internet kwa zana zote muhimu za kila siku.\n\n• Kasi zilizopanuliwa: chaguo 11 kuanzia 0.25x hadi 4.0x moja kwa moja kwenye kichagua kasi.\n\n• Bonyeza na ushikilie kwa 2.0x: shikilia skrini nzima kwa kasi ya 2.0x papo hapo (kama YouTube) kisha achia kurudi kasi ya awali.\n\n• Vitufe 4 vipya vya haraka: Piga picha ya fremu, Rudia video, Kipima muda cha kulala na Pakua video, vyote vipo pia kwenye menyu (⋮).",
                "Upakuaji, kicheza cha nje, marudio na kipima muda",
                "• Upakuaji wa video mahiri: pakua faili za moja kwa moja au fungua dirisha la One UI kwa mitiririko ya HLS/MSE ili kunakili au kushiriki kwenda 1DM+, Seal au YTDLnis.\n\n• Kicheza cha nje na picha ya fremu: fungua video kwenye MX Player au VLC kutoka (⋮) na hifadhi fremu safi kwenye Matunzio.\n\n• Marudio na kipima muda: rudia video za YouTube na HTML5 na simamisha baada ya dakika 5, 15, 30, 45, 60 au mwisho wa video.",
                "Mipangilio ya video na kukuza laini",
                "• Hatua ya kugusa mara mbili: chagua sekunde 5, 10, 15 au 30 kwenye menyu (⋮) au Mipangilio → Vipengele muhimu → Video pamoja na kuhifadhi kiotomatiki kwenye nakala rudufu ya ndani na Google Drive.\n\n• Kukuza na kusogeza kwa ulaini: mwendo wa kukuza kwa vidole na kusogeza umeboreshwa bila kukwama, kwa lugha zote 20.\n\n• Upau mdogo: kurekebisha upau kutoweka baada ya kurudi kutoka chinichini, kubadili programu au kufunga YouTube PiP.",
                "Kutoka kwangu",
                "Mradi huu ninauendeleza na kuutunza bure kabisa, peke yangu na kwa muda wangu wa ziada. Asante sana kwa uelewa na uvumilivu wako pale marekebisho au mawazo mapya yanapochukua muda kidogo zaidi.\n\nUkipata hitilafu au una pendekezo, sehemu bora ni GitHub Issues. Asante kwa kutumia SBrowserX! 😊",
                "Nimeelewa, asante",
                "↓ Sogeza chini ili kuendelea",
                "Issues zilizofungwa",
                "• #40: kurekebisha kukwama wakati wa kukuza kwa vidole na kusogeza ukurasa.\n\n• #6: kuongeza kasi za 0.25x hadi 4.0x na zana za juu za kicheza video.\n\n• #26: kurekebisha upau mdogo baada ya kurudi kutoka chinichini na kufunga YouTube PiP.",
            };
            default: return new String[] {
                "What's New in SBrowserX",
                "★ Video Assistant Pro: Supercharged Video Player",
                "I completely upgraded Samsung Internet's built-in fullscreen video player with all the everyday controls that were missing.\n\n• Extended playback speeds: 11 speed steps from 0.25x to 4.0x (0.25, 0.5, 0.75, 1.0x, 1.25, 1.5, 1.75, 2.0, 2.5, 3.0, and 4.0) right inside the player speed picker.\n\n• Hold video for 2.0x speed: press and hold anywhere on a fullscreen video for instant 2.0x playback (just like YouTube). Release your finger to smoothly return to your previous speed.\n\n• 4 new quick buttons in landscape mode: Capture Frame, Loop Video, Sleep Timer, and Download Video now sit right beside the stock controls on the player bar. Every tool is also available in the 3-dot (⋮) menu in any orientation.",
                "Downloads, External Player, Loop, Sleep Timer & Frames",
                "• Video download & smart stream handling: tap Download Video to save direct files with the built-in or your external downloader. On streaming sites (HLS/MSE), a clean One UI Light/Dark dialog opens with Copy and Share buttons to hand the link off to 1DM+, Seal, or YTDLnis in one tap.\n\n• Open in external player: send direct video streams to MX Player, VLC, or any installed player straight from the 3-dot (⋮) menu, or copy/share protected stream links.\n\n• Capture frame: saves a clean full-resolution video frame directly to your Gallery with zero player UI overlay.\n\n• Seamless loop & sleep timer: loop videos on YouTube and standard HTML5 sites (auto-resets on URL change), and set a sleep timer for 5, 15, 30, 45, 60 minutes, or End of video.",
                "Video Settings, Smooth Pinch-to-Zoom & Polish",
                "• Configurable double-tap seek step: choose 5, 10, 15, or 30 seconds right from the player 3-dot menu (⋮ → Double-tap seek) or in browser settings.\n\n• Where to find the new settings: open Settings → Useful features → Videos. Right below Background play you will find Hold video for 2x speed and Double-tap seek step. All chosen preferences are automatically included in SBrowserX local and Google Drive backups.\n\n• Player UI polish: added a soft top scrim gradient for better title readability, full Light/Dark One UI dialogs, and complete localization across all 20 languages.\n\n• Smooth pinch-to-zoom & scrolling: text reflow now waits cleanly until your pinch gesture finishes instead of querying the DOM every frame, and per-frame system cutout calls that caused UI micro-stutters during scrolling and zooming have been removed.\n\n• Compact address bar: fixed visible-region synchronization after returning from background, switching apps, and closing YouTube PiP so the bar no longer clips or disappears.",
                "From me",
                "This project is developed and maintained completely free of charge, on my own and in my spare time. I truly appreciate your understanding and patience whenever fixes or new ideas take a little extra time.\n\nIf you find a bug or want to suggest a feature, the best place is GitHub Issues: social media and chats get too many notifications, making it easy to miss messages. Thank you for using SBrowserX and helping make it better! 😊",
                "Got it, thanks",
                "↓ Scroll down to continue",
                "Closed issues",
                "• #40: fixed jerky pinch-to-zoom animation and eliminated UI micro-stutters during scrolling and zooming.\n\n• #6: added extended playback speeds from 0.25x to 4.0x and expanded built-in video player controls.\n\n• #26: fixed Compact address bar disappearing or clipping after returning from background, switching apps, and closing YouTube PiP.",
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
