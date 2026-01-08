package com.oplus.aiunit.vision;

import android.content.Context;
import android.util.Size;
import android.view.View;
import android.widget.RadioButton;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ChooseDefinitionDialog.kt */
@SourceDebugExtension({"SMAP\nChooseDefinitionDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChooseDefinitionDialog.kt\ncom/oplus/gallery/pictureeditorpage/app/gifsynthesis/ui/ChooseDefinitionDialog\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,294:1\n1#2:295\n29#3:296\n81#4:297\n*S KotlinDebug\n*F\n+ 1 ChooseDefinitionDialog.kt\ncom/oplus/gallery/pictureeditorpage/app/gifsynthesis/ui/ChooseDefinitionDialog\n*L\n223#1:296\n223#1:297\n*E\n"})
/* loaded from: classes10.dex */
public final class za3 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final Context f12903a;
    public final GifSynthesisViewModel b;
    public Size c = new Size(0, 0);
    public a d;
    public vnb e;
    public RadioButton f;
    public RadioButton g;
    public RadioButton h;
    public Size i;
    public Size j;
    public Size k;

    /* compiled from: ChooseDefinitionDialog.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    /* loaded from: classes10.dex */
    public static final class a extends Enum<a> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        private final String value;
        public static final a STANDARD = new a("STANDARD", 0, "1");
        public static final a HIGH = new a("HIGH", 1, "2");
        public static final a SUPER = new a("SUPER", 2, "3");
        public static final C0601a Companion = new C0601a();

        /* compiled from: ChooseDefinitionDialog.kt */
        /* renamed from: com.oplus.aiunit.vision.za3$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0601a {
        }

        private static final /* synthetic */ a[] $values() {
            return new a[]{STANDARD, HIGH, SUPER};
        }

        static {
            a[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private a(String str, int i, String str2) {
            this.value = str2;
        }

        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }

        public final String getValue() {
            return this.value;
        }
    }

    /* compiled from: ChooseDefinitionDialog.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f12904a;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.STANDARD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.HIGH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[a.SUPER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f12904a = iArr;
        }
    }

    /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x005c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public za3(android.content.Context r4, com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel r5) {
        /*
            r3 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "viewModel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            r3.<init>()
            r3.f12903a = r4
            r3.b = r5
            android.util.Size r4 = new android.util.Size
            r5 = 0
            r4.<init>(r5, r5)
            r3.c = r4
            com.oplus.aiunit.vision.za3$a$a r4 = com.oplus.aiunit.vision.za3.a.Companion
            com.oplus.aiunit.vision.za3$a r0 = com.oplus.aiunit.vision.za3.a.HIGH
            java.lang.String r1 = r0.getValue()
            java.lang.String r2 = "last_chosen_save_definition_type"
            java.lang.String r1 = com.oplus.aiunit.vision.bq4.i(r2, r1)
            r4.getClass()
            if (r1 == 0) goto L_0x0058
            int r4 = r1.hashCode()
            switch(r4) {
                case 49: goto L_0x004c;
                case 50: goto L_0x0041;
                case 51: goto L_0x0035;
                default: goto L_0x0034;
            }
        L_0x0034:
            goto L_0x0058
        L_0x0035:
            java.lang.String r4 = "3"
            boolean r4 = r1.equals(r4)
            if (r4 != 0) goto L_0x003e
            goto L_0x0058
        L_0x003e:
            com.oplus.aiunit.vision.za3$a r4 = com.oplus.aiunit.vision.za3.a.SUPER
            goto L_0x0059
        L_0x0041:
            java.lang.String r4 = "2"
            boolean r4 = r1.equals(r4)
            if (r4 != 0) goto L_0x004a
            goto L_0x0058
        L_0x004a:
            r4 = r0
            goto L_0x0059
        L_0x004c:
            java.lang.String r4 = "1"
            boolean r4 = r1.equals(r4)
            if (r4 != 0) goto L_0x0055
            goto L_0x0058
        L_0x0055:
            com.oplus.aiunit.vision.za3$a r4 = com.oplus.aiunit.vision.za3.a.STANDARD
            goto L_0x0059
        L_0x0058:
            r4 = 0
        L_0x0059:
            if (r4 != 0) goto L_0x005c
            goto L_0x005d
        L_0x005c:
            r0 = r4
        L_0x005d:
            r3.d = r0
            android.util.Size r4 = new android.util.Size
            r4.<init>(r5, r5)
            r3.i = r4
            android.util.Size r4 = new android.util.Size
            r4.<init>(r5, r5)
            r3.j = r4
            android.util.Size r4 = new android.util.Size
            r4.<init>(r5, r5)
            r3.k = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.za3.<init>(android.content.Context, com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel):void");
    }

    public final void a() {
        Size size;
        int i = b.f12904a[this.d.ordinal()];
        if (i == 1) {
            RadioButton radioButton = this.f;
            if (radioButton != null) {
                radioButton.setChecked(true);
            }
            size = this.i;
        } else if (i == 2) {
            RadioButton radioButton2 = this.g;
            if (radioButton2 != null) {
                radioButton2.setChecked(true);
            }
            size = this.j;
        } else if (i == 3) {
            RadioButton radioButton3 = this.h;
            if (radioButton3 != null) {
                radioButton3.setChecked(true);
            }
            size = this.k;
        } else {
            throw new NoWhenBranchMatchedException();
        }
        this.c = size;
        kg8.e("ChooseSaveSizeDialog", "resetChosen chosenType=" + this.d + " saveSize=" + this.c, null);
    }

    public final void b() {
        RadioButton radioButton = this.f;
        if (radioButton != null) {
            radioButton.setChecked(false);
        }
        RadioButton radioButton2 = this.g;
        if (radioButton2 != null) {
            radioButton2.setChecked(false);
        }
        RadioButton radioButton3 = this.h;
        if (radioButton3 != null) {
            radioButton3.setChecked(false);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Integer num;
        if (view != null) {
            num = Integer.valueOf(view.getId());
        } else {
            num = null;
        }
        int i = R$id.gif_synthesis_save_choose_size_standard_definition;
        boolean z = true;
        if (num != null && num.intValue() == i) {
            RadioButton radioButton = this.f;
            if (radioButton == null || radioButton.isChecked()) {
                z = false;
            }
            if (z) {
                b();
                this.d = a.STANDARD;
                a();
                return;
            }
            return;
        }
        int i2 = R$id.gif_synthesis_save_choose_size_high_definition;
        if (num != null && num.intValue() == i2) {
            RadioButton radioButton2 = this.g;
            if (radioButton2 == null || radioButton2.isChecked()) {
                z = false;
            }
            if (z) {
                b();
                this.d = a.HIGH;
                a();
                return;
            }
            return;
        }
        int i3 = R$id.gif_synthesis_save_choose_size_super_definition;
        if (num != null && num.intValue() == i3) {
            RadioButton radioButton3 = this.h;
            if (radioButton3 == null || radioButton3.isChecked()) {
                z = false;
            }
            if (z) {
                b();
                this.d = a.SUPER;
                a();
            }
        }
    }
}
