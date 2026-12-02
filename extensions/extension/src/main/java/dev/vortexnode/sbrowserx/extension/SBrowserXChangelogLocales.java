package dev.vortexnode.sbrowserx.extension;

/**
 * Localized changelog & first-install welcome strings for SBrowserX (20 languages).
 */
public final class SBrowserXChangelogLocales {
    private SBrowserXChangelogLocales() {}

    public static String[] get(String lang) {
        if (lang == null) lang = "en";
        switch (lang) {
            case "ru": return new String[] {
                "Что нового в SBrowserX",
                "★ Нативный тёмный режим Chromium и чистый AMOLED",
                "Эта задача долго не поддавалась: несколько прошлых попыток упирались во внутреннюю логику движка Samsung, и на поиск решения ушло немало времени. Но в итоге мне удалось разобраться в устройстве движка браузера и найти чистое архитектурное решение прямо на его уровне:\n• Отключён тонированный шейдер Samsung (VAX) и затемняющая вуаль (NightDim), а вместо них включён родной тёмный режим Chromium Blink CIELAB.\n• Сайты со своей тёмной темой загружаются сразу в нативном виде без белых вспышек и искажения фирменных цветов.\n• Светлые сайты аккуратно затемняются без красного оттенка, тусклых картинок и перекрашивания иконок и логотипов (защита иконок теперь встроена напрямую в патч тёмного режима, лишний дубль убран из списка патчей).\n• Полностью работает чистый чёрный режим AMOLED #000000 для сайтов и ручное переключение «Светлый/Тёмный» через меню «...». Устаревший переключатель принудительной покраски сайтов скрыт за ненадобностью.",
                "Новые функции",
                "Ярлыки стартовой страницы в адресной строке\n• Добавил отдельный тумблер «Ярлыки в адресной строке» в настройках стартовой страницы SBrowserX (по умолчанию выключен). При тапе по адресной строке сверху появляется аккуратная прокручиваемая карточка с вашими ярлыками; как только начинаете печатать, она уступает место подсказкам поиска, а при стирании текста сразу возвращается.\n\nАвтоматическая высокая контрастность в тёмном режиме\n• Вынес в отдельный опциональный патч Dark Mode: Auto High Contrast (по умолчанию выключен). Он автоматически включает режим высокой контрастности при переходе на тёмную тему и выключает в светлой, а оба переключателя аккуратно объединены в один блок One UI.",
                "Интерфейс One UI и закрытые issues",
                "Нативные переключатели и ползунки One UI 8\n• Перевёл все экраны настроек SBrowserX на системные тумблеры One UI 8 и исправил обрезанные ползунки на всех слайдерах.\n\nНовая логика бирюзовых точек («Новое»)\n• Переработал индикаторы новых настроек: бирюзовая точка больше не исчезает от простого пролистывания или открытия раздела. Теперь она пропадает только после того, как вы измените состояние самой настройки, либо по истечении заданного числа дней.\n\nРешённые задачи на GitHub\n• В этом обновлении решены и закрываются issues: #12, #14, #16, #17, #20.",
                "От автора проекта",
                "SBrowserX разрабатывается и поддерживается полностью бесплатно, своими силами и в свободное время. Буду очень благодарен за понимание и терпение, если на исправления или новые идеи уходит чуть больше времени.\n\nЕсли вы нашли ошибку или хотите предложить новую функцию, лучше всего писать в Issues на GitHub: в соцсетях и чатах приходит слишком много уведомлений, поэтому там легко что-то упустить. Спасибо, что пользуетесь SBrowserX и помогаете делать его лучше! 😊",
                "Спасибо, всё понятно",
                "↓ Пролистайте список до конца",
            };
            case "uk": return new String[] {
                "Що нового в SBrowserX",
                "★ Нативний темний режим Chromium і чистий AMOLED",
                "Ця задача довго не піддавалась: кілька попередніх спроб упиралися у внутрішню логіку рушія Samsung, і на пошук рішення пішло чимало часу. Але зрештою мені вдалося розібратися в роботі рушія браузера та знайти чисте архітектурне рішення:\n• Вимкнено тонований шейдер Samsung (VAX) і затемнювальну вуаль (NightDim), натомість увімкнено рідний темний режим Chromium Blink CIELAB.\n• Сайти зі своєю темною темою завантажуються відразу нативно без білих спалахів і спотворення кольорів.\n• Світлі сайти охайно затемнюються без червоного відтінку, тьмяних зображень та інверсії іконок і логотипів (захист іконок тепер вбудовано напряму в патч темного режиму).\n• Працює чистий чорний режим AMOLED #000000 для сайтів і ручне перемикання «Світлий/Темний» у меню «...». Застарілий перемикач примусового фарбування сайтів приховано.",
                "Нові функції",
                "Ярлики стартової сторінки в адресному рядку\n• Додав окремий перемикач «Ярлики в адресному рядку» в налаштуваннях стартової сторінки (вимкнено за замовчуванням). При натисканні на адресний рядок зверху відкривається картка з вашими ярликами, яка ховається під час введення тексту.\n\nАвтоматична висока контрастність у темному режимі\n• Виніс в окремий опціональний патч Dark Mode: Auto High Contrast (вимкнено за замовчуванням). Автоматично вмикає високу контрастність у темній темі та вимикає у світлій, обидва перемикачі об'єднані в один блок One UI.",
                "Інтерфейс One UI та закриті issues",
                "Нативні перемикачі й повзунки One UI 8\n• Перевів усі екрани налаштувань SBrowserX на системні перемикачі One UI 8 і виправив обрізані повзунки.\n\nНова логіка бірюзових точок («Нове»)\n• Бірюзова точка більше не зникає від звичайного прокручування чи відкриття розділу. Тепер вона зникає лише після зміни самої настройки або після завершення заданої кількості днів.\n\nВирішені задачі на GitHub\n• У цьому оновленні вирішено та закриваються issues: #12, #14, #16, #17, #20.",
                "Від автора проєкту",
                "SBrowserX розробляється і підтримується повністю безкоштовно, власними силами й у вільний час. Буду дуже вдячний за розуміння і терпіння.\n\nЯкщо ви знайшли помилку або маєте пропозицію, найкраще писати в Issues на GitHub. Дякую, що користуєтесь SBrowserX! 😊",
                "Дякую, усе зрозуміло",
                "↓ Прогорніть список до кінця",
            };
            case "es": return new String[] {
                "Novedades en SBrowserX",
                "★ Modo oscuro nativo de Chromium y AMOLED puro",
                "Este problema me costó bastante resolver porque los intentos anteriores chocaban con la lógica interna del motor de Samsung. Al final logré entender el motor del navegador y aplicar una solución limpia:\n• Desactivado el sombreado teñido de Samsung (VAX) y la capa tenue (NightDim) para usar el modo oscuro nativo Chromium Blink CIELAB.\n• Los sitios con tema oscuro propio cargan de forma nativa sin destellos blancos ni colores alterados.\n• Los sitios claros se oscurecen limpiamente sin tinte rojizo, imágenes opacas ni iconos invertidos.\n• AMOLED puro #000000 y el cambio manual Claro/Oscuro en el menú ... funcionan por completo; el interruptor antiguo fue ocultado.",
                "Nuevas funciones",
                "Accesos directos en la barra de direcciones\n• Añadí un interruptor en los ajustes de la página de inicio (desactivado por defecto) para mostrar tus accesos directos arriba al tocar la barra de direcciones.\n\nAlto contraste automático en modo oscuro\n• Disponible como parche opcional Dark Mode: Auto High Contrast (desactivado por defecto) en una sola tarjeta One UI.",
                "Interfaz One UI e issues resueltas",
                "• Cambié todos los ajustes de SBrowserX a interruptores nativos de One UI 8 y corregí los deslizadores cortados.\n• Los puntos turquesa de «Nuevo» ya no desaparecen al desplazarte o abrir un menú: solo se quitan al cambiar el ajuste o al cumplirse los días configurados.\n• Issues resueltas y cerradas en GitHub: #12, #14, #16, #17, #20.",
                "Del autor del proyecto",
                "SBrowserX se desarrolla y mantiene de forma totalmente gratuita y en mi tiempo libre. Gracias por tu paciencia y comprensión. Para errores o sugerencias, abre una issue en GitHub. ¡Gracias por usar SBrowserX! 😊",
                "Gracias, entendido",
                "↓ Desplázate hasta el final",
            };
            case "pt": return new String[] {
                "Novidades no SBrowserX",
                "★ Modo escuro nativo do Chromium e AMOLED puro",
                "Esse problema deu trabalho para resolver porque as tentativas anteriores esbarravam no motor interno da Samsung. No fim consegui entender o motor do navegador e criar uma solução limpa:\n• Desativei o shader tingido da Samsung (VAX) e a camada escurecida (NightDim), ativando o modo escuro nativo Chromium Blink CIELAB.\n• Sites com tema escuro próprio carregam nativamente sem clarões brancos nem cores distorcidas.\n• Sites claros escurecem sem tom avermelhado, imagens apagadas ou ícones invertidos.\n• AMOLED puro #000000 e a troca manual Claro/Escuro no menu ... funcionam perfeitamente; o interruptor antigo foi ocultado.",
                "Novos recursos",
                "Atalhos na barra de endereços\n• Adicionei uma opção nas configurações da página inicial (desativada por padrão) para exibir seus atalhos no topo ao tocar na barra de endereços.\n\nAlto contraste automático no modo escuro\n• Separado no patch opcional Dark Mode: Auto High Contrast (desativado por padrão) em um único cartão One UI.",
                "Interface One UI e issues resolvidas",
                "• Atualizei todas as telas do SBrowserX para interruptores nativos One UI 8 e corrigi os controles deslizantes cortados.\n• Os pontos turquesa de «Novo» não somem mais apenas ao rolar ou abrir a tela: só desaparecem quando você altera a opção ou após o prazo configurado.\n• Issues resolvidas e fechadas no GitHub: #12, #14, #16, #17, #20.",
                "Do autor do projeto",
                "O SBrowserX é desenvolvido gratuitamente no meu tempo livre. Obrigado pela paciência e compreensão. Para bugs ou sugestões, abra uma issue no GitHub. Obrigado por usar o SBrowserX! 😊",
                "Obrigado, entendi",
                "↓ Role até o final",
            };
            case "de": return new String[] {
                "Neu in SBrowserX",
                "★ Nativer Chromium-Dunkelmodus & echtes AMOLED",
                "Dieses Problem war lange schwer zu knacken, da frühere Versuche an Samsungs interner Engine-Logik scheiterten. Schließlich konnte ich die Browser-Engine sauber entschlüsseln und direkt dort ansetzen:\n• Samsungs getönter Shader (VAX) und das abgedunkelte Overlay (NightDim) sind deaktiviert; stattdessen läuft der native Chromium-Blink-CIELAB-Dunkelmodus.\n• Websites mit eigenem Dunkelmodus laden direkt nativ ohne weiße Blitze oder Farbverfälschung.\n• Helle Seiten werden sauber abgedunkelt ohne Rotstich, matte Bilder oder invertierte Symbole.\n• Echtes #000000 AMOLED und der manuelle Hell/Dunkel-Schalter im ...-Menü funktionieren einwandfrei; der veraltete Schalter wurde ausgeblendet.",
                "Neue Funktionen",
                "Startseiten-Verknüpfungen in der Adressleiste\n• Neuer Schalter in den Startseiten-Einstellungen (standardmäßig aus), der beim Tippen auf die Adressleiste deine Verknüpfungen oben einblendet.\n\nAutomatischer hoher Kontrast im Dunkelmodus\n• Als eigener optionaler Patch Dark Mode: Auto High Contrast (standardmäßig aus) in einer gemeinsamen One-UI-Karte.",
                "One-UI-Oberfläche & geschlossene Issues",
                "• Alle SBrowserX-Einstellungen nutzen jetzt native One-UI-8-Schalter und sauber ausgerichtete Schieberegler.\n• Türkise «Neu»-Punkte verschwinden nicht mehr durch bloßes Scrollen oder Öffnen, sondern erst beim Umschalten der Option oder nach Ablauf der eingestellten Tage.\n• Gelöste und geschlossene GitHub-Issues: #12, #14, #16, #17, #20.",
                "Vom Entwickler",
                "SBrowserX wird komplett kostenlos in meiner Freizeit entwickelt. Danke für deine Geduld und dein Verständnis. Bitte melde Fehler oder Ideen über GitHub Issues. Danke fürs Nutzen von SBrowserX! 😊",
                "Verstanden, danke",
                "↓ Bis nach unten scrollen",
            };
            case "fr": return new String[] {
                "Nouveautés dans SBrowserX",
                "★ Mode sombre natif Chromium et AMOLED pur",
                "Ce problème a résisté longtemps car mes essais précédents se heurtaient à la logique interne du moteur Samsung. J'ai fini par comprendre le fonctionnement du moteur et trouver une solution propre :\n• Le shader teinté Samsung (VAX) et le voile sombre (NightDim) sont désactivés au profit du mode sombre natif Chromium Blink CIELAB.\n• Les sites déjà sombres s'affichent nativement sans flash blanc ni couleurs altérées.\n• Les sites clairs s'assombrissent proprement sans teinte rouge, images ternes ni icônes inversées.\n• L'AMOLED pur #000000 et la bascule manuelle Clair/Sombre dans le menu ... fonctionnent parfaitement ; l'ancien bouton inutile est masqué.",
                "Nouvelles fonctionnalités",
                "Raccourcis dans la barre d'adresse\n• J'ai ajouté un interrupteur dans les paramètres de la page de démarrage (désactivé par défaut) pour afficher vos raccourcis en haut lors d'un appui sur la barre d'adresse.\n\nContraste élevé automatique en mode sombre\n• Proposé dans le patch optionnel Dark Mode: Auto High Contrast (désactivé par défaut), regroupé dans une seule carte One UI.",
                "Interface One UI et issues résolues",
                "• Tous les écrans SBrowserX utilisent désormais les interrupteurs natifs One UI 8 avec des curseurs corrigés.\n• Les points turquoise « Nouveau » ne disparaissent plus au simple défilement : ils s'effacent uniquement lorsque vous modifiez le réglage ou après le délai choisi.\n• Issues GitHub résolues et fermées : #12, #14, #16, #17, #20.",
                "Du développeur",
                "SBrowserX est développé gratuitement sur mon temps libre. Merci pour votre patience et votre compréhension. Pour tout bug ou idée, ouvrez une issue sur GitHub. Merci d'utiliser SBrowserX ! 😊",
                "Merci, c'est compris",
                "↓ Faites défiler jusqu'en bas",
            };
            case "it": return new String[] {
                "Novità in SBrowserX",
                "★ Modalità scura nativa Chromium e AMOLED puro",
                "Questo problema ha richiesto molto tempo perché i tentativi precedenti si scontravano con la logica interna del motore Samsung. Alla fine sono riuscito a trovare una soluzione pulita direttamente nel motore del browser:\n• Disattivati lo shader colorato Samsung (VAX) e il velo scuro (NightDim) a favore della modalità scura nativa Chromium Blink CIELAB.\n• I siti con tema scuro nativo si caricano subito senza flash bianchi né colori distorti.\n• I siti chiari si scuriscono senza dominante rossa, immagini spente o icone invertite.\n• AMOLED puro #000000 e il cambio manuale Chiaro/Scuro nel menu ... funzionano completamente; il vecchio interruttore è nascosto.",
                "Nuove funzioni",
                "Scorciatoie nella barra degli indirizzi\n• Ho aggiunto un interruttore nelle impostazioni della pagina iniziale (disattivato di default) per mostrare le tue scorciatoie in alto al tocco della barra degli indirizzi.\n\nContrasto elevato automatico in modalità scura\n• Spostato nel patch opzionale Dark Mode: Auto High Contrast (disattivato di default) in un'unica scheda One UI.",
                "Interfaccia One UI e issue chiuse",
                "• Tutte le schermate di SBrowserX ora usano gli interruttori nativi One UI 8 e cursori corretti.\n• I pallini turchesi «Nuovo» non spariscono più scorrendo o aprendo una sezione, ma solo quando modifichi l'impostazione o allo scadere dei giorni impostati.\n• Issue GitHub risolte e chiuse: #12, #14, #16, #17, #20.",
                "Dallo sviluppatore",
                "SBrowserX è sviluppato gratuitamente nel mio tempo libero. Grazie per la pazienza e comprensione. Per bug o suggerimenti apri una issue su GitHub. Grazie per usare SBrowserX! 😊",
                "Capito, grazie",
                "↓ Scorri fino in fondo",
            };
            case "pl": return new String[] {
                "Co nowego w SBrowserX",
                "★ Natywny tryb ciemny Chromium i prawdziwy AMOLED",
                "Ten problem długo nie dawał się rozwiązać, bo wcześniejsze próby rozbijały się o wewnętrzną logikę silnika Samsunga. Ostatecznie udało mi się rozgryźć działanie silnika przeglądarki i wdrożyć czyste rozwiązanie:\n• Wyłączono barwiący shader Samsunga (VAX) oraz przyciemniającą nakładkę (NightDim), włączając natywny tryb ciemny Chromium Blink CIELAB.\n• Strony z własnym ciemnym motywem ładują się natywnie bez białych błysków i przekłamań kolorów.\n• Jasne strony ściemniają się czysto, bez czerwonego zafarbu, przyciemnionych obrazków i odwróconych ikon.\n• Prawdziwy AMOLED #000000 oraz ręczne przełączanie Jasny/Ciemny w menu ... działają bez zarzutu; stary przełącznik został ukryty.",
                "Nowe funkcje",
                "Skróty strony startowej w pasku adresu\n• Dodałem przełącznik w ustawieniach strony startowej (domyślnie wyłączony), który po kliknięciu paska adresu pokazuje Twoje skróty u góry ekranu.\n\nAutomatyczny wysoki kontrast w trybie ciemnym\n• Wydzielony jako opcjonalny patch Dark Mode: Auto High Contrast (domyślnie wyłączony) w jednej karcie One UI.",
                "Interfejs One UI i zamknięte zgłoszenia",
                "• Wszystkie ekrany ustawień SBrowserX korzystają teraz z natywnych przełączników One UI 8 i poprawionych suwaków.\n• Turkusowe kropki «Nowość» nie znikają już od samego przewijania: znikają dopiero po zmianie ustawienia lub po upływie ustawionej liczby dni.\n• Rozwiązane i zamknięte zgłoszenia na GitHubie: #12, #14, #16, #17, #20.",
                "Od autora projektu",
                "SBrowserX rozwijam całkowicie za darmo w wolnym czasie. Dziękuję za cierpliwość i wyrozumiałość. Błędy i pomysły najlepiej zgłaszać w GitHub Issues. Dzięki za korzystanie z SBrowserX! 😊",
                "Dzięki, rozumiem",
                "↓ Przewiń do końca",
            };
            case "tr": return new String[] {
                "SBrowserX Yenilikleri",
                "★ Yerel Chromium Karanlık Mod ve Gerçek AMOLED",
                "Bu sorun uzun süre çözülmedi çünkü önceki denemeler Samsung motorunun iç mantığına takılıyordu. Sonunda tarayıcı motorunun yapısını çözüp doğrudan motor düzeyinde temiz bir çözüm buldum:\n• Samsung'un renk bozan gölgelendiricisi (VAX) ve mat katmanı (NightDim) kapatıldı, yerine yerel Chromium Blink CIELAB karanlık modu etkinleştirildi.\n• Kendi karanlık temasına sahip siteler beyaz parlama ve renk bozulması olmadan doğal yüklenir.\n• Açık siteler kırmızı ton, soluk görseller veya ters dönmüş simgeler olmadan kararır.\n• Gerçek #000000 AMOLED ve ... menüsünden manuel Açık/Karanlık geçişi sorunsuz çalışır; eski düğme gizlendi.",
                "Yeni özellikler",
                "Adres çubuğunda başlangıç sayfası kısayolları\n• Başlangıç sayfası ayarlarına (varsayılan kapalı) adres çubuğuna dokununca kısayollarınızı üstte gösteren ayrı bir anahtar ekledim.\n\nKaranlık modda otomatik yüksek kontrast\n• İsteğe bağlı Dark Mode: Auto High Contrast yaması (varsayılan kapalı) olarak tek One UI kartında sunuldu.",
                "One UI arayüzü ve kapatılan kayıtlar",
                "• Tüm SBrowserX ayar ekranları yerel One UI 8 anahtarlarına geçirildi ve kesik kaydırıcılar düzeltildi.\n• Yeni ayarları gösteren turkuaz noktalar artık sadece kaydırınca kaybolmaz; yalnızca ayarı değiştirdiğinizde veya belirlenen gün sayısı dolunca kaybolur.\n• GitHub üzerinde çözülen ve kapatılan sorunlar: #12, #14, #16, #17, #20.",
                "Geliştiriciden",
                "SBrowserX tamamen ücretsiz olarak boş zamanlarımda geliştiriliyor. Sabrınız ve anlayışınız için teşekkürler. Hata veya öneriler için GitHub Issues kullanabilirsiniz. SBrowserX kullandığınız için teşekkürler! 😊",
                "Anladım, teşekkürler",
                "↓ En alta kaydırın",
            };
            case "ar": return new String[] {
                "الجديد في SBrowserX",
                "★ الوضع الداكن الأصلي من Chromium وAMOLED النقي",
                "استغرقت هذه المشكلة وقتاً طويلاً لأن المحاولات السابقة كانت تصطدم بالمنطق الداخلي لمحرك سامسونج. لكنني تمكنت أخيراً من فهم آلية المحرك وإيجاد حل معماري نظيف:\n• تعطيل مرشح سامسونج الملوّن (VAX) وطبقة التعتيم (NightDim) وتفعيل الوضع الداكن الأصلي Chromium Blink CIELAB.\n• المواقع ذات الوضع الداكن الأصلي تعمل مباشرة دون وميض أبيض أو تشويه للألوان.\n• المواقع الفاتحة تصبح داكنة بنعومة دون احمرار أو بهتان الصور أو عكس الأيقونات.\n• وضع AMOLED النقي #000000 والتبديل اليدوي من قائمة ... يعملان بالكامل.",
                "ميزات جديدة",
                "اختصارات الصفحة الرئيسية في شريط العنوان\n• أضفت خياراً في إعدادات الصفحة الرئيسية (معطّل افتراضياً) لإظهار اختصاراتك في الأعلى عند النقر على شريط العنوان.\n\nالتباين العالي التلقائي في الوضع الداكن\n• متاح كتصحيح اختياري Dark Mode: Auto High Contrast (معطّل افتراضياً) ضمن بطاقة One UI واحدة.",
                "واجهة One UI والمشكلات المغلقة",
                "• تحويل جميع شاشات إعدادات SBrowserX إلى مفاتيح One UI 8 الأصلية وإصلاح أشرطة التمرير.\n• النقاط الفيروزية للإعدادات الجديدة لا تختفي بمجرد التمرير، بل فقط عند تغيير الإعداد أو انتهاء المدة المحددة.\n• تم حل وإغلاق المشكلات على GitHub: #12, #14, #16, #17, #20.",
                "من مطوّر المشروع",
                "يتم تطوير SBrowserX مجاناً بالكامل في وقت فراغي. شكراً لصبركم وتفهمكم. لأي خطأ أو اقتراح، يُرجى فتح Issue على GitHub. شكراً لاستخدامكم SBrowserX! 😊",
                "حسناً، شكراً",
                "↓ مرّر للأسفل حتى النهاية",
            };
            case "fa": return new String[] {
                "تازه‌های SBrowserX",
                "★ حالت تاریک بومی Chromium و AMOLED خالص",
                "حل این مشکل زمان زیادی برد چون تلاش‌های قبلی به منطق داخلی موتور سامسونگ برخورد می‌کرد. در نهایت توانستم ساختار موتور مرورگر را بررسی کنم و راه‌حل تمیزی پیاده کنم:\n• فیلتر رنگی سامسونگ (VAX) و لایه کدرکننده (NightDim) غیرفعال شد و حالت تاریک بومی Chromium Blink CIELAB فعال گردید.\n• سایت‌های دارای تم تاریک بدون فلش سفید و تغییر رنگ بارگذاری می‌شوند.\n• سایت‌های روشن بدون ته‌رنگ قرمز، تصاویر کدر یا برعکس شدن آیکون‌ها تاریک می‌شوند.\n• حالت AMOLED #000000 و تغییر دستی روشن/تاریک در منوی ... کاملاً کار می‌کند.",
                "ویژگی‌های جدید",
                "میانبرهای صفحه شروع در نوار آدرس\n• یک کلید جداگانه در تنظیمات صفحه شروع (به‌طور پیش‌فرض خاموش) اضافه کردم تا با لمس نوار آدرس میانبرها در بالا نمایش داده شوند.\n\nکنتراست بالای خودکار در حالت تاریک\n• به‌صورت پچ اختیاری Dark Mode: Auto High Contrast (پیش‌فرض خاموش) در یک کارت One UI.",
                "رابط One UI و مسائل بسته‌شده",
                "• همه صفحات تنظیمات SBrowserX به کلیدهای بومی One UI 8 منتقل شد و اسلایدرها اصلاح شدند.\n• نقطه‌های فیروزه‌ای تنظیمات جدید دیگر با اسکرول ساده ناپدید نمی‌شوند و فقط پس از تغییر تنظیم یا پایان زمان تعیین‌شده حذف می‌شوند.\n• مسائل حل‌شده در GitHub: #12, #14, #16, #17, #20.",
                "از توسعه‌دهنده",
                "SBrowserX کاملاً رایگان و در اوقات فراغت توسعه داده می‌شود. از صبر و همراهی شما سپاسگزارم. لطفاً خطاها و پیشنهادها را در GitHub Issues ثبت کنید. 😊",
                "متوجه شدم، ممنون",
                "↓ تا پایان اسکرول کنید",
            };
            case "hi": return new String[] {
                "SBrowserX में नया क्या है",
                "★ नेटिव Chromium डार्क मोड और शुद्ध AMOLED",
                "इस समस्या को हल करने में काफी समय लगा क्योंकि पिछली कोशिशें Samsung इंजन के अंदरूनी लॉजिक से टकरा रही थीं। आखिरकार मैं ब्राउज़र इंजन की कार्यप्रणाली समझकर सीधा समाधान बना पाया:\n• Samsung का टिंटेड शेडर (VAX) और धुंधली परत (NightDim) बंद कर दी गई है और नेटिव Chromium Blink CIELAB डार्क मोड चालू है।\n• अपनी डार्क थीम वाली साइटें बिना सफेद फ्लैश या रंग बिगड़े खुलती हैं।\n• हल्की साइटें बिना लाल टिंट, फीकी तस्वीरों या उल्टे आइकन के डार्क होती हैं।\n• शुद्ध #000000 AMOLED और ... मेनू से मैनुअल लाइट/डार्क स्विच पूरी तरह काम करता है।",
                "नए फ़ीचर",
                "एड्रेस बार में स्टार्ट पेज शॉर्टकट\n• स्टार्ट पेज सेटिंग्स में एक अलग टॉगल (डिफ़ॉल्ट बंद) जोड़ा है जिससे एड्रेस बार टैप करने पर ऊपर आपके शॉर्टकट दिखते हैं।\n\nडार्क मोड में ऑटो हाई कॉन्ट्रास्ट\n• वैकल्पिक पैच Dark Mode: Auto High Contrast (डिफ़ॉल्ट बंद) के रूप में एक ही One UI कार्ड में जोड़ा गया।",
                "One UI इंटरफ़ेस और हल हुए issues",
                "• सभी SBrowserX सेटिंग्स को नेटिव One UI 8 स्विच पर शिफ्ट किया और कटे हुए स्लाइडर ठीक किए।\n• नई सेटिंग्स के फ़िरोज़ी डॉट अब सिर्फ़ स्क्रॉल करने से नहीं हटते; वे केवल सेटिंग बदलने या तय समय पूरा होने पर हटते हैं।\n• GitHub पर हल और बंद किए गए issues: #12, #14, #16, #17, #20।",
                "डेवलपर की ओर से",
                "SBrowserX पूरी तरह मुफ़्त और खाली समय में बनाया जाता है। आपके धैर्य और समझ के लिए धन्यवाद। किसी भी बग या सुझाव के लिए GitHub Issues का उपयोग करें! 😊",
                "समझ गया, धन्यवाद",
                "↓ नीचे तक स्क्रॉल करें",
            };
            case "zh": return new String[] {
                "SBrowserX 更新日志",
                "★ 原生 Chromium 深色模式与纯黑 AMOLED",
                "这个问题困扰了很久，之前的几次尝试都受限于三星内核的内部机制，花了不少时间排查。最终我摸清了浏览器内核的处理方式，并实现了干净的底层方案：\n• 禁用了三星的偏色着色器 (VAX) 和变暗遮罩 (NightDim)，直接启用原生 Chromium Blink CIELAB 深色模式。\n• 自带深色主题的网站原生加载，无白屏闪烁和色彩失真。\n• 浅色网站平滑变暗，不再泛红、图片发灰或图标反色（图标保护已直接整合进深色模式补丁）。\n• 纯黑 #000000 AMOLED 与菜单栏手动明暗切换完全可用，冗余旧开关已隐藏。",
                "新增功能",
                "地址栏显示起始页快捷方式\n• 在 SBrowserX 起始页设置中新增独立开关（默认关闭）。点击地址栏时顶部显示可滚动的快捷方式卡片，输入文字时自动隐藏。\n\n深色模式自动高对比度\n• 独立为可选补丁 Dark Mode: Auto High Contrast（默认关闭），两个开关合并在同一张 One UI 卡片中。",
                "One UI 界面优化与已关闭 Issues",
                "• 所有 SBrowserX 设置页面已替换为原生 One UI 8 开关，并修复了滑块裁切问题。\n• 重构了新功能青色圆点逻辑：不再因滚动或打开页面就消失，仅在你实际切换该设置或超过设定天数后才消失。\n• 本次更新已解决并关闭 GitHub Issues：#12, #14, #16, #17, #20。",
                "来自开发者",
                "SBrowserX 完全免费，由我利用业余时间独立维护。感谢你的耐心与理解。如有问题或建议，欢迎在 GitHub Issues 反馈！😊",
                "好的，明白了",
                "↓ 请向下滚动到底部",
            };
            case "ja": return new String[] {
                "SBrowserX の新機能",
                "★ ネイティブ Chromium ダークモード & 純黒 AMOLED",
                "この課題はなかなか手強く、これまでの試みは Samsung エンジンの内部挙動に阻まれて時間がかかりました。最終的にブラウザエンジンの仕組みを突き止め、クリーンな解決策を実装できました：\n• Samsung 独自の着色シェーダー (VAX) と暗転レイヤー (NightDim) を無効化し、ネイティブの Chromium Blink CIELAB ダークモードを有効化。\n• ダークテーマ対応サイトは白フラッシュや色ズレなしで自然に読み込まれます。\n• ライトサイトも赤みや画像のくすみ、アイコン反転なしで綺麗に暗転します。\n• 純黒 #000000 AMOLED と「...」メニューからの手動ライト/ダーク切替も完全に動作します。",
                "新機能",
                "アドレスバーにスタートページのショートカットを表示\n• スタートページ設定に個別トグル（初期値オフ）を追加。アドレスバーをタップすると上部にショートカットが表示され、文字入力を始めると隠れます。\n\nダークモード時の自動ハイコントラスト\n• 任意の独立パッチ Dark Mode: Auto High Contrast（初期値オフ）として 1 つの One UI カードに統合しました。",
                "One UI 改善と解決済み Issue",
                "• すべての SBrowserX 設定画面をネイティブ One UI 8 スイッチに刷新し、スライダーの表示切れを修正しました。\n• 新機能を示すターコイズ点の仕様を改善：スクロールや画面を開いただけでは消えず、実際に設定を変更するか設定日数が経過したときのみ消えます。\n• 解決してクローズする GitHub Issues：#12, #14, #16, #17, #20。",
                "開発者より",
                "SBrowserX は空き時間に個人で完全無料開発しています。ご理解とご辛抱に感謝します。不具合やご要望は GitHub Issues までお寄せください！ 😊",
                "わかりました",
                "↓ 一番下までスクロールしてください",
            };
            case "ko": return new String[] {
                "SBrowserX 새로운 기능",
                "★ 네이티브 Chromium 다크 모드 및 순수 AMOLED",
                "이 문제는 이전 시도들이 삼성 엔진 내부 동작에 막혀 해결까지 시간이 꽤 걸렸습니다. 결국 브라우저 엔진 구조를 파악해 깔끔한 해결책을 적용했습니다:\n• 삼성의 색 왜곡 셰이더(VAX)와 어두운 오버레이(NightDim)를 비활성화하고 네이티브 Chromium Blink CIELAB 다크 모드를 활성화했습니다.\n• 자체 다크 테마 사이트는 흰색 깜빡임이나 색상 왜곡 없이 자연스럽게 표시됩니다.\n• 밝은 사이트도 붉은 기운, 탁한 이미지, 아이콘 반전 없이 깔끔하게 어두워집니다.\n• 순수 #000000 AMOLED 및 ... 메뉴 수동 라이트/다크 전환이 정상 작동하며 불필요한 구형 토글을 숨겼습니다.",
                "새 기능",
                "주소창 시작 페이지 바로가기\n• 시작 페이지 설정에 별도 토글(기본 꺼짐)을 추가했습니다. 주소창을 누르면 상단에 바로가기 카드가 나타나고 입력을 시작하면 숨겨집니다.\n\n다크 모드 자동 고대비\n• 선택형 패치 Dark Mode: Auto High Contrast(기본 꺼짐)로 분리하고 하나의 One UI 카드로 통합했습니다.",
                "One UI 개선 및 해결된 이슈",
                "• 모든 SBrowserX 설정 화면을 네이티브 One UI 8 스위치로 교체하고 잘리던 슬라이더를 수정했습니다.\n• 새 기능 청록색 점 로직을 개편해 스크롤이나 화면 열기만으로는 사라지지 않고, 실제로 설정을 변경하거나 지정된 기간이 지나야 사라집니다.\n• 해결 및 종료되는 GitHub 이슈: #12, #14, #16, #17, #20.",
                "개발자 한마디",
                "SBrowserX는 여가 시간에 혼자 무료로 개발하고 있습니다. 기다려 주시고 이해해 주셔서 감사합니다. 버그나 제안은 GitHub Issues에 남겨 주세요! 😊",
                "확인했습니다",
                "↓ 끝까지 스크롤해 주세요",
            };
            case "id": return new String[] {
                "Yang Baru di SBrowserX",
                "★ Mode Gelap Chromium Asli & AMOLED Murni",
                "Masalah ini cukup lama sulit dipecahkan karena percobaan sebelumnya terbentur logika internal mesin Samsung. Akhirnya saya berhasil memahami cara kerja mesin browser dan menerapkan solusi yang bersih:\n• Menonaktifkan shader berwarna Samsung (VAX) dan lapisan redup (NightDim), lalu mengaktifkan mode gelap asli Chromium Blink CIELAB.\n• Situs dengan tema gelap bawaan tampil langsung tanpa kilatan putih atau warna berubah.\n• Situs terang digelapkan rapi tanpa rona merah, gambar kusam, atau ikon terbalik.\n• AMOLED murni #000000 dan tombol Terang/Gelap manual di menu ... bekerja penuh; tombol lama disembunyikan.",
                "Fitur Baru",
                "Pintasan halaman awal di bilah alamat\n• Saya menambahkan sakelar terpisah di pengaturan halaman awal (nonaktif secara bawaan) untuk menampilkan pintasan di bagian atas saat mengetuk bilah alamat.\n\nKontras tinggi otomatis di mode gelap\n• Dipisahkan menjadi patch opsional Dark Mode: Auto High Contrast (nonaktif bawaan) dalam satu kartu One UI.",
                "Antarmuka One UI & Issue Terselesaikan",
                "• Semua layar pengaturan SBrowserX kini memakai sakelar One UI 8 asli dengan slider yang diperbaiki.\n• Titik toska «Baru» tidak lagi hilang hanya karena menggulir atau membuka menu, melainkan hanya saat Anda mengubah pengaturan atau setelah masa hari berakhir.\n• Issue GitHub yang diselesaikan dan ditutup: #12, #14, #16, #17, #20.",
                "Dari pengembang",
                "SBrowserX dikembangkan sepenuhnya gratis di waktu luang saya. Terima kasih atas kesabaran dan pengertiannya. Untuk laporan bug atau saran, silakan buka GitHub Issues! 😊",
                "Mengerti, terima kasih",
                "↓ Gulir sampai ke bawah",
            };
            case "vi": return new String[] {
                "Có gì mới trong SBrowserX",
                "★ Chế độ tối Chromium gốc & AMOLED thuần đen",
                "Vấn đề này mất khá nhiều thời gian vì các thử nghiệm trước đều vướng logic nội bộ của nhân Samsung. Cuối cùng tôi đã tìm ra cách xử lý gọn gàng ngay ở tầng nhân trình duyệt:\n• Tắt bộ lọc ám màu Samsung (VAX) và lớp làm tối (NightDim), bật chế độ tối gốc Chromium Blink CIELAB.\n• Trang web có giao diện tối sẵn tải trực tiếp không nháy trắng hay lệch màu.\n• Trang sáng chuyển tối mượt mà không ám đỏ, mờ ảnh hay đảo màu biểu tượng.\n• Chế độ AMOLED #000000 và chuyển Sáng/Tối thủ công trong menu ... hoạt động đầy đủ; nút cũ dư thừa đã được ẩn.",
                "Tính năng mới",
                "Lối tắt trang bắt đầu trên thanh địa chỉ\n• Tôi đã thêm công tắc riêng trong cài đặt trang bắt đầu (mặc định tắt) để hiện thẻ lối tắt ở phía trên khi chạm vào thanh địa chỉ.\n\nTự động tương phản cao trong chế độ tối\n• Tách thành bản vá tùy chọn Dark Mode: Auto High Contrast (mặc định tắt) gom gọn trong một thẻ One UI.",
                "Giao diện One UI & Các issue đã đóng",
                "• Chuyển toàn bộ màn hình cài đặt SBrowserX sang công tắc One UI 8 gốc và sửa lỗi thanh trượt bị cắt.\n• Chấm xanh ngọc báo tính năng mới không còn biến mất khi chỉ cuộn xem: chấm chỉ tắt khi bạn thực sự đổi cài đặt hoặc hết số ngày đã đặt.\n• Các issue GitHub đã giải quyết và đóng: #12, #14, #16, #17, #20.",
                "Từ tác giả",
                "SBrowserX được phát triển hoàn toàn miễn phí trong thời gian rảnh. Cảm ơn sự kiên nhẫn và ủng hộ của bạn. Mọi báo lỗi hoặc góp ý vui lòng gửi qua GitHub Issues! 😊",
                "Đã hiểu, cảm ơn",
                "↓ Cuộn xuống cuối danh sách",
            };
            case "nl": return new String[] {
                "Nieuw in SBrowserX",
                "★ Native Chromium Donkere Modus & Echt AMOLED",
                "Dit probleem bleek lang lastig omdat eerdere pogingen vastliepen op de interne engine-logica van Samsung. Uiteindelijk heb ik de werking van de browserengine ontrafeld en een schone oplossing gemaakt:\n• Samsungs getinte shader (VAX) en donkere sluier (NightDim) zijn uitgeschakeld; de native Chromium Blink CIELAB donkere modus is nu actief.\n• Sites met een eigen donker thema laden direct zonder witte flits of kleurvervorming.\n• Lichte sites worden netjes verduisterd zonder rode tint, doffe afbeeldingen of omgekeerde pictogrammen.\n• Echt #000000 AMOLED en handmatig Licht/Donker schakelen via het ...-menu werken volledig; de verouderde schakelaar is verborgen.",
                "Nieuwe functies",
                "Snelkoppelingen in de adresbalk\n• Ik heb een aparte schakelaar toegevoegd in de startpagina-instellingen (standaard uit) die bij tikken op de adresbalk je snelkoppelingen bovenaan toont.\n\nAutomatisch hoog contrast in donkere modus\n• Uitgebracht als optionele patch Dark Mode: Auto High Contrast (standaard uit) binnen één One UI-kaart.",
                "One UI-interface & opgeloste issues",
                "• Alle SBrowserX-instellingen gebruiken nu native One UI 8-schakelaars en herstelde schuifregelaars.\n• Turquoise «Nieuw»-stippen verdwijnen niet meer door alleen te scrollen of een scherm te openen, maar pas als je de instelling aanpast of de ingestelde dagen verstrijken.\n• Opgeloste en gesloten GitHub-issues: #12, #14, #16, #17, #20.",
                "Van de ontwikkelaar",
                "SBrowserX wordt volledig gratis in mijn vrije tijd ontwikkeld. Bedankt voor je geduld en begrip. Meld bugs of ideeën graag via GitHub Issues. Bedankt voor het gebruiken van SBrowserX! 😊",
                "Begrepen, bedankt",
                "↓ Scroll naar beneden",
            };
            case "sw": return new String[] {
                "Mapya kwenye SBrowserX",
                "★ Hali ya Giza Asili ya Chromium na AMOLED Halisi",
                "Tatizo hili lilichukua muda mrefu kwa sababu majaribio ya awali yalikwama kwenye mfumo wa ndani wa injini ya Samsung. Hatimaye nilifanikiwa kuelewa injini ya kivinjari na kuweka suluhisho safi:\n• Kichujio cha rangi cha Samsung (VAX) na giza hafifu (NightDim) vimezimwa, na hali ya giza asili ya Chromium Blink CIELAB imewashwa.\n• Tovuti zenye giza asili zinafunguka bila mwanga mweupe wala kuharibu rangi.\n• Tovuti nyepesi zinatiwa giza vizuri bila rangi nyekundu wala kugeuza ikoni.\n• AMOLED halisi #000000 na kubadili Mwanga/Giza kwenye menyu ya ... vinafanya kazi kikamilifu.",
                "Vipengele Vipya",
                "Njia za mkato kwenye upau wa anwani\n• Nimeongeza swichi katika mipangilio ya ukurasa wa mwanzo (imezimwa kwa chaguo-msingi) kuonyesha njia za mkato juu unapogusa upau wa anwani.\n\nUtofautishaji wa juu otomatiki kwenye hali ya giza\n• Imetengwa kama kiraka cha hiari Dark Mode: Auto High Contrast (kimezimwa kwa chaguo-msingi) ndani ya kadi moja ya One UI.",
                "Muonekano wa One UI na Masuala Yaliyofungwa",
                "• Skrini zote za mipangilio za SBrowserX sasa zinatumia swichi asili za One UI 8 na vitelezi vilivyorekebishwa.\n• Nukta za kijani za mipangilio mipya hazipotei tena kwa kusogeza tu, bali unapobadilisha mpangilio au muda uliowekwa ukipita.\n• Masuala yaliyotatuliwa na kufungwa kwenye GitHub: #12, #14, #16, #17, #20.",
                "Kutoka kwa msanidi",
                "SBrowserX inatengenezwa bure kabisa katika muda wangu wa ziada. Asante kwa uvumilivu wako. Tafadhali ripoti hitilafu au mapendekezo kupitia GitHub Issues! 😊",
                "Asante, nimeelewa",
                "↓ Sogeza hadi chini",
            };
            default: return new String[] {
                "What's New in SBrowserX",
                "★ Native Chromium Dark Mode & True AMOLED",
                "This one took a long time to crack: earlier attempts kept running into Samsung's internal engine logic, and finding a reliable fix took real effort. In the end, I figured out how the browser engine handles it and built a clean architectural fix right at the engine level:\n• Disabled Samsung's tinted dark shader (VAX) and dimming veil (NightDim), switching directly to native Chromium Blink CIELAB dark mode.\n• Websites with their own dark theme load natively with zero white flash and accurate brand colors.\n• Light websites darken smoothly with no red tint, dim images, or inverted icons and logos (icon protection is now built directly into the dark mode patch, removing the duplicate patch from the list).\n• True #000000 AMOLED mode for websites and manual Light/Dark toggling from the ... menu work smoothly, and the obsolete force-darken toggle is hidden.",
                "New Features",
                "Start Page Shortcuts in the Address Bar\n• Added a separate 'Shortcuts in address bar' toggle in SBrowserX Start Page settings (off by default). Tapping the address bar shows a clean scrollable card of your shortcuts at the top; it hides as soon as you start typing and returns when you clear the text.\n\nAuto High Contrast in Dark Mode\n• Moved into an optional standalone patch 'Dark Mode: Auto High Contrast' (off by default). It automatically enables High Contrast in Dark Mode and turns it off in Light Mode, with both toggles grouped cleanly inside one One UI card.",
                "One UI Polish & Closed Issues",
                "Native One UI 8 Switches & Sliders\n• Upgraded all SBrowserX settings screens to native One UI 8 switches and fixed clipped thumbs on every slider.\n\nReworked Turquoise 'New' Indicator Dots\n• Reworked how new-feature dots behave: a turquoise dot no longer disappears just from scrolling or opening a section. It now clears only when you actually toggle the setting or after the configured number of days.\n\nResolved GitHub Issues\n• This update resolves and closes issues: #12, #14, #16, #17, #20.",
                "From the developer",
                "SBrowserX is built and maintained completely free of charge, solo, and in my spare time. Thank you for your patience and understanding if fixes or new ideas take a little time.\n\nFor bug reports and feature requests, please open an issue on GitHub (social media and chats get too many notifications and messages are easy to miss). Thank you for using SBrowserX and helping make it better! 😊",
                "Got it, thanks",
                "↓ Scroll down to the bottom",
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
