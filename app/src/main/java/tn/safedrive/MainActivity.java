package tn.safedrive;

import android.app.Activity;
import android.app.AlertDialog;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.widget.*;

public class MainActivity extends Activity {
    int navy = Color.rgb(16, 48, 70), teal = Color.rgb(0, 125, 112);
    int pale = Color.rgb(239, 247, 245), ink = Color.rgb(28, 49, 62);
    boolean arabic = true, driving = false;
    int checked = 0;
    LinearLayout page;
    TextView status;
    String[] arTasks = {"ربط حزام الأمان", "ضبط المرايا والمقعد", "وضع الهاتف جانباً", "التأكد من سلامة الإطارات"};
    String[] frTasks = {"Attacher la ceinture", "Régler les rétroviseurs et le siège", "Mettre le téléphone de côté", "Vérifier les pneus"};

    @Override public void onCreate(Bundle b) { super.onCreate(b); showHome(); }

    String t(String a, String f) { return arabic ? a : f; }
    TextView text(String s, int size, int color, boolean bold) {
        TextView v = new TextView(this); v.setText(s); v.setTextSize(size); v.setTextColor(color);
        if (bold) v.setTypeface(null, Typeface.BOLD);
        v.setGravity(arabic ? Gravity.RIGHT : Gravity.LEFT);
        v.setPadding(4, 8, 4, 8);
        return v;
    }
    void base(String title) {
        page = new LinearLayout(this); page.setOrientation(LinearLayout.VERTICAL);
        page.setPadding(22, 20, 22, 18); page.setBackgroundColor(Color.WHITE);
        page.setLayoutDirection(arabic ? View.LAYOUT_DIRECTION_RTL : View.LAYOUT_DIRECTION_LTR);
        ScrollView scroll = new ScrollView(this); scroll.addView(page);
        setContentView(scroll);
        TextView brand = text("SafeDrive TN  •  " + title, 23, navy, true); page.addView(brand);
        Button lang = new Button(this); lang.setText(arabic ? "Français" : "العربية");
        lang.setOnClickListener(v -> { arabic = !arabic; showHome(); }); page.addView(lang);
    }
    Button btn(String label, Runnable action) {
        Button b = new Button(this); b.setText(label); b.setTextColor(Color.WHITE);
        b.setBackgroundTintList(android.content.res.ColorStateList.valueOf(teal));
        b.setOnClickListener(v -> action.run());
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-1, -2); lp.setMargins(0, 8, 0, 8);
        page.addView(b, lp); return b;
    }
    void showHome() {
        driving = false; base(t("رفيقك للقيادة الآمنة", "Votre compagnon de conduite sûre"));
        TextView intro = text(t("قيادة أهدأ. انتباه أكبر. طريق أكثر أماناً.", "Conduite plus calme. Plus d'attention. Des routes plus sûres."), 18, ink, false);
        page.addView(intro);
        TextView note = text(t("تذكيرات توعوية لا تعوّض الانتباه أو قوانين المرور.", "Des rappels de prévention qui ne remplacent ni la vigilance ni le code de la route."), 14, teal, true);
        page.addView(note);
        btn(t("ابدأ فحص ما قبل الرحلة", "Vérification avant départ"), this::showChecklist);
        btn(t("وضع القيادة", "Mode conduite"), this::showDrive);
        btn(t("نصائح السلامة", "Conseils de sécurité"), this::showTips);
        btn(t("تقييم الرحلة", "Bilan du trajet"), this::showScore);
    }
    void showChecklist() {
        base(t("فحص ما قبل الرحلة", "Avant de partir"));
        checked = 0;
        page.addView(text(t("ضع علامة على كل خطوة بعد التحقق منها:", "Cochez chaque point après vérification :"), 16, ink, false));
        String[] tasks = arabic ? arTasks : frTasks;
        for (String task : tasks) {
            CheckBox c = new CheckBox(this); c.setText(task); c.setTextSize(17); c.setPadding(4, 10, 4, 10);
            c.setOnCheckedChangeListener((v, yes) -> { checked += yes ? 1 : -1; });
            page.addView(c);
        }
        btn(t("إنهاء الفحص", "Terminer"), () -> {
            if (checked == 4) showDrive();
            else new AlertDialog.Builder(this).setMessage(t("يرجى إكمال الفحص قبل الانطلاق.", "Veuillez terminer la vérification avant de partir.")).setPositiveButton("OK", null).show();
        });
        btn(t("رجوع", "Retour"), this::showHome);
    }
    void showDrive() {
        driving = true; base(t("وضع القيادة", "Mode conduite"));
        page.addView(text(t("اترك الهاتف ولا تتفاعل مع الشاشة أثناء السياقة.", "Laissez le téléphone et n’interagissez pas avec l’écran en conduisant."), 19, ink, true));
        page.addView(text(t("تذكير: احترم السرعة، اترك مسافة أمان، وتوقف عند التعب.", "Rappel : respectez la vitesse, gardez vos distances et arrêtez-vous en cas de fatigue."), 17, teal, false));
        status = text(t("الرحلة في وضع التذكير", "Rappels de trajet activés"), 16, ink, false); page.addView(status);
        btn(t("أنهيت الرحلة (بعد التوقف بأمان)", "Trajet terminé (à l’arrêt)"), this::showScore);
        btn(t("العودة إلى الرئيسية", "Accueil"), this::showHome);
    }
    void showTips() {
        base(t("نصائح السلامة", "Conseils de sécurité"));
        String[] tips = arabic ?
            new String[]{"لا تستعمل الهاتف أثناء القيادة.","خفّف السرعة قرب المدارس وممرات المشاة.","اترك مسافة كافية بينك وبين السيارة أمامك.","لا تقد إذا كنت متعباً أو تحت تأثير مواد تؤثر على التركيز.","استعمل حزام الأمان في كل المقاعد."} :
            new String[]{"N’utilisez pas le téléphone en conduisant.","Réduisez la vitesse près des écoles et passages piétons.","Gardez une distance suffisante avec le véhicule devant vous.","Ne conduisez pas si vous êtes fatigué ou sous l’effet de substances.","Portez la ceinture sur tous les sièges."};
        for (String s : tips) page.addView(text("• " + s, 17, ink, false));
        btn(t("رجوع", "Retour"), this::showHome);
    }
    void showScore() {
        base(t("تقييم الرحلة", "Bilan du trajet"));
        page.addView(text(t("قيّم سلوكك بعد إيقاف السيارة في مكان آمن:", "Évaluez votre conduite après avoir garé le véhicule en sécurité :"), 17, ink, false));
        final RatingBar rating = new RatingBar(this); rating.setNumStars(5); rating.setStepSize(1); rating.setRating(5); page.addView(rating);
        final CheckBox belt = new CheckBox(this); belt.setText(t("جميع الركاب استعملوا حزام الأمان", "Tous les passagers portaient leur ceinture")); page.addView(belt);
        final CheckBox phone = new CheckBox(this); phone.setText(t("لم أستعمل الهاتف أثناء القيادة", "Je n’ai pas utilisé le téléphone en conduisant")); page.addView(phone);
        btn(t("احسب التقييم", "Calculer le bilan"), () -> {
            int score = Math.round(rating.getRating() * 10) + (belt.isChecked() ? 25 : 0) + (phone.isChecked() ? 25 : 0);
            new AlertDialog.Builder(this).setTitle(t("نتيجة توعوية", "Résultat préventif"))
                .setMessage(t("مؤشرك: ", "Votre indice : ") + score + "/100\n" + t("هذا تقييم ذاتي توعوي وليس قياساً علمياً لمهارة القيادة.", "Auto-évaluation indicative, pas une mesure scientifique de vos capacités."))
                .setPositiveButton("OK", (d,w) -> showHome()).show();
        });
        btn(t("الرئيسية", "Accueil"), this::showHome);
    }
}
