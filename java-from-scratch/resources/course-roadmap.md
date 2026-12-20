# Course roadmap

<div dir="rtl">

## Module 1 - Java Basics

- **[00 - Course Intro](../00-course-intro/README.md)**: إيه هو الكورس ده، وليه Java، وكل درس ماشي إزاي (واجب، تطبيق عملي، أكواد وملفات PDF)، وإزاي تتعلم البرمجة صح في عصر الـAI.
- **[01 - Start Here](../01-start-here/README.md)**: يعني إيه Java، والبرنامج بيشتغل إزاي (Compiler و Bytecode و JVM)، والفرق بين JDK و JRE و JVM، و Write Once Run Anywhere، ويعني إيه IDE.
- **[02 - Install Java & IntelliJ IDEA](../02-install-java-intellij-idea/README.md)**: في الفيديو ده هنسطّب الـ JDK و IntelliJ IDEA خطوة بخطوة، ونكتب أول برنامج Java ونشغّله سوا.
- **[03 - Java Syntax](../03-java-syntax/README.md)**: شكل أي برنامج Java، وأول برنامج سطر بسطر، والأوامر بتتنفذ بالترتيب، والأقواس والـIndentation، وأشهر أخطاء المبتدئين.
- **[04 - Output](../04-output/README.md)**: في الدرس ده هنتعلم إزاي نتحكم في الكلام اللي بيظهر على الشاشة في Java: الفرق بين print و println، طباعة الأرقام والنصوص، والـ Escape Characters زي \n و \t و \".
- **[05 - Comments](../05-comments/README.md)**: يعني إيه Comment، والفرق بين Single-Line و Multi-Line، وإزاي توقف سطر من غير ما تمسحه (Comment Out).
- **[06 - Errors](../06-errors/README.md)**: الغلط شيء طبيعي. أنواع الأخطاء التلاتة في Java (Compile و Runtime و Logic)، وإزاي تقرا رسالة الغلط وتصلّحه.

## Module 2 - Variables & Data

- **[07 - Variables Part 1](../07-variables-part-1/README.md)**: المتغيرات هي أساس أي برنامج. هنفهم يعني إيه Variable، والـint، وإزاي نعمله ونطبعه ونغيّر قيمته، والفرق بين Declaration و Assignment.
- **[08 - Variables Part 2 (float & double)](../08-variables-part-2-float-double/README.md)**: ليه محتاجين أرقام عشرية، ويعني إيه Data Types، والفرق بين float و double، وإمتى تستخدم كل واحد.
- **[09 - char](../09-char/README.md)**: النوع char: حرف واحد بين single quotes، حروف وأرقام ورموز، وإزاي نغيّره ونطبعه.
- **[10 - boolean](../10-boolean/README.md)**: النوع boolean: يا true يا false بس، وبحروف صغيرة (Java حساسة للحروف)، وبنستخدمه فين.
- **[11 - String](../11-string/README.md)**: النوع String: تخزين النصوص بين double quotes، والفرق بين char و String، وليه String بيبدأ بـS كابيتال، وطباعة النصوص.
- **[12 - byte short long](../12-byte-short-long/README.md)**: باقي أنواع الأعداد الصحيحة: byte و short و long، ومدى كل نوع، وحرف L في آخر الـlong، وملخص لكل الـData Types.
- **[13 - Type Casting](../13-type-casting/README.md)**: إزاي تحوّل double لـ int أو نص لرقم؟ هنفهم الـWidening والـNarrowing، والـCasting في القسمة، و Integer.parseInt.
- **[14 - User Input](../14-user-input/README.md)**: خلّي المستخدم هو اللي يدخّل البيانات: import للـScanner، وإزاي نعمله بـ System.in، ونقرأ نص بـ nextLine، وأرقام بـ nextInt و nextDouble، و true/false بـ nextBoolean، ونتجنّب فخ nextInt + nextLine.

## Module 3 - Operators & Strings

- **[15 - Arithmetic](../15-arithmetic/README.md)**: نستخدم البيانات في الحسابات: الجمع والطرح والضرب والقسمة بالـ Arithmetic Operators في جافا، وليه 10 / 3 بتطلع 3 (وإزاي 10.0 / 3 بتحلها)، ونفهم الـ Modulus % بمثال الشوكولاتة، ونتعرف على ++ و --.
- **[16 - Assign & Compare](../16-assign-compare/README.md)**: علامة = بتخزّن قيمة، و == بتقارن. هنتعلم الـ Assignment Operators زي += و -= و *= و /= و %=، والـ Comparison Operators زي == و != و > و < و >= و <= اللي دايمًا بتطلّع true أو false، وبعدين نطبّق ببرنامج score.
- **[17 - Logical Operators](../17-logical-operators/README.md)**: نربط أكتر من شرط مع بعض بالـ AND (&&) والـ OR (||) والـ NOT (!): جدول الحقيقة، وإزاي نستخدمهم مع عمليات المقارنة زي age >= 18 && age <= 30، وبعدين نطبّق بـ hasID و hasTicket وواجب hasLicense.
- **[18 - Strings Part 1](../18-strings-part-1/README.md)**: نخزّن النصوص بالـ String، ونربطها بالـ + (وليه "Age " + 22 + 3 بتطبع Age 223)، والفرق بين String و char، و length() و toUpperCase() و toLowerCase()، وبعدين برنامج الاسم الكامل والواجب.
- **[19 - Strings Part 2](../19-strings-part-2/README.md)**: نتعامل مع النصوص بشكل عملي: charAt والـ index اللي بيبدأ من صفر، و contains و startsWith و endsWith، و indexOf و lastIndexOf، و substring و replace و trim و isEmpty، و equals بدل ==، و equalsIgnoreCase، وليه الـ String اسمه Immutable.
- **[20 - Math](../20-math/README.md)**: العمليات الرياضية الجاهزة في جافا: Math.max و min و abs و sqrt و pow (وليه ^ مش أُس)، والفرق بين round و ceil و floor، وأرقام عشوائية من 1 لـ 10، و Math.PI، وبعدين واجب حساب الوتر وسؤال Bonus للجذر التكعيبي.

## Module 4 - Conditions

- **[21 - if else](../21-if-else/README.md)**: البرنامج بيبدأ ياخد قرارات: if و else، وإزاي البرنامج بيفكر بـ true و false، والفرق بين = و ==، وأشهر أخطاء المبتدئين، وبعدين برنامج ناجح ولا راسب وواجب زوجي ولا فردي.
- **[22 - else if & Nested if](../22-else-if-nested-if/README.md)**: نتعامل مع أكتر من احتمال بالـ else if (وليه ترتيب الشروط مهم)، ونحط if جوّه if بالـ nested if، ونكتب قرارات قصيرة بالـ ternary operator، وبعدين برنامج التقدير وواجب خصم المتجر.
- **[23 - switch](../23-switch/README.md)**: نختار الكود حسب قيمة واحدة بالـ switch: case و break و default، وإيه اللي بيحصل لو نسينا الـ break (fall through)، وإمتى نستخدم switch وإمتى else if، وبعدين قايمة كافيه وواجب آلة حاسبة.

## Module 5 - Loops

- **[24 - for Loop](../24-for-loop/README.md)**: بطّل تكتب نفس السطر كذا مرة: يعني إيه Loop، والأجزاء التلاتة للـ for loop (البداية والشرط والتحديث)، وإزاي بتتنفّذ خطوة بخطوة، وسؤال سريع، وغلطة < و <=، وبعدين العدّ التصاعدي والتنازلي.
- **[25 - while Loop](../25-while-loop/README.md)**: كرّر الكود طالما الشرط صحيح: شكل الـ while loop، ومثال لعبة فيها 3 محاولات، وإيه اللي بيحصل لو نسيت i++ (Infinite Loop)، وسؤال سريع، وبعدين حل الواجب سطر سطر على الشاشة.
- **[26 - do while](../26-do-while/README.md)**: الحلقة اللي بتتنفّذ مرة على الأقل: شكل الـ do while، وإزاي بتتنفّذ خطوة بخطوة، والفرق بينها وبين while جنب بعض، والتحقق من إدخال اليوزر بالـ Scanner، وسؤال سريع، وبعدين حل التلات برامج سطر سطر.
- **[27 - Nested Loops, break & continue](../27-nested-loops-break-continue/README.md)**: لوب جوه لوب: مثال الطلاب والاختبارات خطوة بخطوة، وإزاي الـ break بتوقف اللوب (وخدعة مشهورة في الامتحانات)، وإزاي الـ continue بتتخطّى لفة، وبعدين تطبيق الأيام والمهام اللي بيستخدم التلاتة، وحل الواجب.

## Module 6 - Arrays

- **[28 - Arrays](../28-arrays/README.md)**: خزّن قيم كتير تحت اسم واحد: يعني إيه Array (صناديق مترقّمة)، وإزاي ننشئها، وليه الـ index بيبدأ من 0، وتعديل قيمة، والـ length، وغلطة ArrayIndexOutOfBoundsException، وبعدين حل الواجب في IntelliJ.
- **[29 - Loop Through an Array](../29-loop-through-an-array/README.md)**: اطبع كل العناصر من غير ما تكتب println كذا مرة: الـ for loop مع الـ length، وليه < مش <=، وطباعة الأسماء بأرقامها، وجمع الدرجات، والـ for each، والبدء من index 1، وحل الواجب.
- **[30 - Array Algorithms](../30-array-algorithms/README.md)**: حل مشاكل حقيقية بالـ Array: نجيب أكبر وأصغر رقم بالـ loop، والدوال الجاهزة Arrays.stream max و min، والمتوسط مع (double)، والبحث الخطي بالـ boolean والـ break، ومكان جملة Not found، وسؤال سريع، وحل الواجب.
- **[31 - 2D Arrays](../31-2d-arrays/README.md)**: خزّن جدول كامل في متغير واحد: يعني إيه 2D Array، وإنشاء int[][]، والوصول لعنصر بـ grades[row][col]، وطباعة كل حاجة بالـ Nested Loops، والغلطة الشائعة col < grades.length بدل grades[row].length، وسؤال سريع، وحل الواجب.

## Module 7 - Methods

- **[32 - Methods](../32-methods/README.md)**: بطّل تكرر نفس الكود: يعني إيه Function (مثال مكنة القهوة)، والفرق بين Function وMethod في جافا، وكتابة أول Method اسمها sayHello، واستدعاءها مرة وكذا مرة، وليه التعريف لوحده مش كفاية من غير استدعاء، وأجزاء static void sayHello()، وMethod تانية welcome، وحل الواجب.
- **[33 - Parameters](../33-parameters/README.md)**: خلّي نفس الـ Method تشتغل ببيانات مختلفة: يعني إيه Parameter، وgreet(String name)، واتنين Parameters وليه الترتيب مهم، وPrintSum وPrintSub بالأرقام، وإزاي نتجنب القسمة على صفر بالـ if، والفرق بين Parameter وArgument، وحل واجب calculateTotal.
- **[34 - Return Values](../34-return-values/README.md)**: خلّي الـ Method ترجّعلك النتيجة بدل ما تطبعها: الفرق بين void وreturn، وتحويل printSum من void لـ int، وليه الاستدعاء لوحده ما بيطبعش حاجة، وتخزين النتيجة في متغير، واستخدامها مباشرة في الطباعة وفي عملية تانية (523)، وإنهاء الـ Method بدري بـ return; في checkNumber، وحل واجب calculateArea.
- **[35 - Overloading & Scope](../35-overloading-scope/README.md)**: اسم واحد للـ Method بـ Parameters مختلفة: Overloading للـ add بعدد الـ Parameters (7 و6) وبالـ Data Type (3.5)، وليه تغيير الـ Return Type لوحده مش كفاية، ويعني إيه Scope، والمتغير اللي برّه الـ main والمتغير اللي جوّه الـ Method (cannot find symbol)، والـ Shadowing (1000 بدل 11)، وحل واجب calculate وshowBonus.

## Projects

- **[36 - Project 1 Challenge](../36-project-1-challenge/README.md)**: أول تحدي عملي بعد أساسيات جافا: مدير درجات الطلاب. ابدأ من int[] grades = {80, 95, 70, 88, 60} واطبع كل الدرجات والمجموع والمتوسط وأعلى وأقل درجة باستخدام Array وMethods وreturn. وقّف الفيديو وحاول تحل بنفسك، والحل كامل في الفيديو الجاي.
- **[37 - Project 1 Solution](../37-project-1-solution/README.md)**: الحل الكامل لمشروع جافا 01 خطوة بخطوة: تسلسل البرنامج من الـ main، وprintGrades بـ for-each، وcalculateTotal (393)، وcalculateAverage مع التحويل لـ double (78.6)، وfindHighest (95) وfindLowest (60) بمقارنة كل درجة. الـ Arrays والـ Loops والـ Methods والـ return شغالين مع بعض.
- **[38 - Project 2 Challenge](../38-project-2-challenge/README.md)**: تاني تحدي عملي في جافا: برنامج إدارة المصاريف الشخصية في الـ Console بقائمة 4 اختيارات (إضافة مصروف، عرض المصاريف، الإحصائيات، خروج). هتشوف تجربتين تشغيل حقيقيين والنواتج المطلوبة (الإجمالي والمتوسط والأعلى والأقل وعدد المصاريف)، وتلميح للـ main (Scanner وdouble[] expenses وcount وdo-while)، وبعدين وقّف الفيديو ونفّذه بنفسك. الحل كامل في الفيديو الجاي.
- **[39 - Project 2 Solution](../39-project-2-solution/README.md)**: الحل الكامل لمشروع جافا 02 (إدارة المصاريف الشخصية): الـ Scanner والـ Array بتاعة المصاريف ومتغير count، وshowMenu، ولفة do-while مع switch (choice)، وcase 1 مع التحقق من امتلاء الـ Array والمبلغ السالب، وaddExpense وviewExpenses وshowStatistics وcalculateTotal (500.0) وcalculateAverage (166.66…) وfindHighest (200.0) وfindLowest (100.0)، والخروج والـ default.

</div>
