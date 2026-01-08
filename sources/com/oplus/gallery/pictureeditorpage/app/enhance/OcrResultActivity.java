package com.oplus.gallery.pictureeditorpage.app.enhance;

import android.content.ActivityNotFoundException;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.ActionBar;
import androidx.core.view.WindowInsetsCompat;
import com.coui.appcompat.bottomnavigation.COUINavigationView;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.oplus.aiunit.vision.ape;
import com.oplus.aiunit.vision.hma;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kim;
import com.oplus.aiunit.vision.mok;
import com.oplus.aiunit.vision.r84;
import com.oplus.aiunit.vision.voe;
import com.oplus.aiunit.vision.wud;
import com.oplus.aiunit.vision.y11;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.photoeditor.R$drawable;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class OcrResultActivity extends BaseActivity {
    public static final /* synthetic */ int F = 0;
    public ClipboardManager D;
    public COUIToolbar A = null;
    public COUINavigationView B = null;
    public EditText C = null;
    public int E = 0;

    /* loaded from: classes10.dex */
    public class a extends ape {
        public a(BaseActivity baseActivity) {
            super(baseActivity);
        }

        @Override // com.oplus.aiunit.vision.ape, com.oplus.aiunit.vision.zya, com.oplus.aiunit.vision.hma
        public final void o(WindowInsetsCompat windowInsetsCompat) {
            super.o(windowInsetsCompat);
            OcrResultActivity.this.y(-1);
        }
    }

    /* loaded from: classes10.dex */
    public class b extends InputFilter.LengthFilter {
        public b() {
            super(30000);
        }

        @Override // android.text.InputFilter.LengthFilter, android.text.InputFilter
        public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
            int max = getMax() - (spanned.length() - (i4 - i3));
            OcrResultActivity ocrResultActivity = OcrResultActivity.this;
            if (max <= 0) {
                int i5 = OcrResultActivity.F;
                ocrResultActivity.getClass();
                kim.g(R$string.common_input_exceed_limit);
                return "";
            } else if (max >= i2 - i) {
                return null;
            } else {
                int i6 = OcrResultActivity.F;
                ocrResultActivity.getClass();
                kim.g(R$string.common_input_exceed_limit);
                int i7 = max + i;
                int i8 = i7 - 1;
                if (Character.isHighSurrogate(charSequence.charAt(i8))) {
                    if (i8 == i) {
                        return "";
                    }
                    i7 = i8;
                }
                return charSequence.subSequence(i, i7);
            }
        }
    }

    public static void i0(OcrResultActivity ocrResultActivity, String str) {
        if (!TextUtils.isEmpty(str)) {
            Intent intent = new Intent("action.nearme.note.textnote");
            intent.putExtra("extra_ocr_result", (CharSequence) str);
            intent.setPackage((String) y11.f.j.getValue());
            try {
                ocrResultActivity.startActivity(intent);
            } catch (ActivityNotFoundException e) {
                kg8.K("OcrResultActivity", "note had been uninstalled!", e);
                throw e;
            }
        } else {
            kg8.K("OcrResultActivity", "text or activity is null", null);
        }
    }

    @Override // com.oplus.gallery.foundation.ui.BaseUiActivity, com.oplus.aiunit.vision.obe
    public final void Y0(WindowInsetsCompat windowInsetsCompat) {
        int i;
        COUINavigationView cOUINavigationView = this.B;
        if (cOUINavigationView != null) {
            ViewGroup.LayoutParams layoutParams = cOUINavigationView.getLayoutParams();
            if (!W()) {
                i = i1(true);
            } else {
                i = 0;
            }
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.setMargins(0, 0, 0, i);
                this.B.setLayoutParams(marginLayoutParams);
            }
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity
    @NonNull
    public final Context Z(@NonNull Context context) {
        Context Z = super.Z(context);
        Intrinsics.checkNotNullParameter(this, "activity");
        return Z;
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, com.oplus.gallery.foundation.ui.systembar.ActivitySystemBarController.a
    public final hma i() {
        return new a(this);
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(@Nullable Bundle bundle) {
        Bundle extras;
        Menu menu;
        super.onCreate(bundle);
        setContentView(R$layout.picture3d_activity_ocr_result);
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.toolbar);
        this.A = cOUIToolbar;
        cOUIToolbar.getMenu().clear();
        this.A.setNavigationIcon(R$drawable.picture3d_back_arrow_white_selector);
        this.A.setTitle(com.oplus.gallery.photoeditor.R$string.picture3d_enhance_text_ocr);
        setSupportActionBar(this.A);
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.setDisplayHomeAsUpEnabled(true);
        }
        this.B = (COUINavigationView) findViewById(R$id.navigation_tool);
        EditText editText = (EditText) findViewById(R$id.text_content);
        this.C = editText;
        editText.setFilters(new InputFilter[]{new b()});
        if (!voe.h(getApplicationContext(), (String) y11.f.j.getValue()) && (menu = this.B.getMenu()) != null) {
            int size = menu.size();
            for (int i = 0; i < size; i++) {
                MenuItem item = menu.getItem(i);
                if (item != null && R$id.navigation_save_note == item.getItemId()) {
                    item.setVisible(false);
                }
            }
        }
        this.A.setNavigationOnClickListener(new r84(this, 2));
        this.B.setOnNavigationItemSelectedListener(new mok(this, 9));
        this.C.addTextChangedListener(new wud(this));
        Intent intent = getIntent();
        if (!(intent == null || (extras = intent.getExtras()) == null)) {
            String string = extras.getString("ocr_result_text");
            if (!TextUtils.isEmpty(string)) {
                this.E = string.length();
                EditText editText2 = this.C;
                if (editText2 != null) {
                    editText2.setText(string);
                }
            }
        }
    }
}
