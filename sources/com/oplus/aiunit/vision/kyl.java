package com.oplus.aiunit.vision;

import android.app.Application;
import android.graphics.Bitmap;
import com.oplus.aiunit.vision.wp4;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import com.oplus.gallery.framework.abilities.editing.sink.IAvSink;
import com.oplus.gallery.photoeditor.R$array;
import com.oplus.gallery.photoeditor.R$color;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.base.processor.entry.ColorSizeEntry$BoldStateEntry;
import com.oplus.gallery.photoeditor.base.processor.entry.ColorSizeEntry$ColorEntry;
import com.oplus.gallery.photoeditor.common.drawable.EditableDrawable;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.operating.OperatingType;
import com.oplus.gallery.photoeditor.editingvvm.text.TextBeanId;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: TextVM.kt */
@SourceDebugExtension({"SMAP\nTextVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/text/TextVM\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,533:1\n13330#2:534\n13331#2:536\n1#3:535\n1864#4,3:537\n*S KotlinDebug\n*F\n+ 1 TextVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/text/TextVM\n*L\n266#1:534\n266#1:536\n430#1:537,3\n*E\n"})
/* loaded from: classes10.dex */
public final class kyl extends s96 {
    public k8i<List<sl6>> f;
    public k8i<List<pya>> g;
    public k8i<dyl> h;
    public vq5 i;
    public com.oplus.gallery.framework.abilities.editing.sink.a k;
    public List<? extends Pair<? extends ColorSizeEntry$ColorEntry, ? extends ColorSizeEntry$ColorEntry>> j = CollectionsKt.emptyList();
    public final m l = new m(this);
    public final l m = new l(this);
    public final c n = new c(this);
    public final b o = new b(this);
    public final n p = new n(this);
    public final k q = new k(this);
    public final a r = new a(this);

    /* compiled from: TextVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends irk<ie7, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ kyl f6544a;

        public a(kyl kyl) {
            this.f6544a = kyl;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(ie7 ie7) {
            boolean z;
            Bitmap bitmap;
            ie7 ie72 = ie7;
            Intrinsics.checkNotNullParameter(ie72, BusinessConstants.PARAM_ARG);
            kyl kyl = this.f6544a;
            vq5 vq5 = kyl.i;
            if (vq5 == null || vq5.b()) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                kg8.c("TextVM", 3, nyl.INSTANCE);
                ie72.a(false, true);
            } else {
                vq5 vq52 = kyl.i;
                if (vq52 != null) {
                    bitmap = vq52.f();
                } else {
                    bitmap = null;
                }
                kyl.f9810a.B(new k08(1, bitmap, kyl, ie72));
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: TextVM.kt */
    /* loaded from: classes10.dex */
    public static final class b extends n67<Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ kyl f6545a;

        public b(kyl kyl) {
            this.f6545a = kyl;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.n67
        public final Unit b() {
            kyl kyl = this.f6545a;
            AvEffect.g0.f14105a.getClass();
            s96.g(kyl, new w67(AvEffect.g0.b), OperatingType.ONLY_RECORD, false, null, 12);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: TextVM.kt */
    /* loaded from: classes10.dex */
    public static final class c extends n67<Pair<? extends ColorSizeEntry$ColorEntry, ? extends ColorSizeEntry$ColorEntry>> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ kyl f6546a;

        public c(kyl kyl) {
            this.f6546a = kyl;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.n67
        public final Pair<? extends ColorSizeEntry$ColorEntry, ? extends ColorSizeEntry$ColorEntry> b() {
            dyl dyl;
            kyl kyl = this.f6546a;
            xpa xpa = kyl.c;
            if (xpa == null || (dyl = (dyl) han.b(xpa, "TextVM/UiState")) == null) {
                dyl = new dyl(null, null, false, 0, null, 31);
            }
            return (Pair) kyl.j.get(dyl.d);
        }
    }

    /* compiled from: TextVM.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isAddBg;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(boolean z) {
            super(0);
            this.$isAddBg = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[notifyChangeBackground] isAddBg: " + this.$isAddBg;
        }
    }

    /* compiled from: TextVM.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[notifyChangeBackground] isAddBg is same";
        }
    }

    /* compiled from: TextVM.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ ColorSizeEntry$BoldStateEntry $state;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(ColorSizeEntry$BoldStateEntry colorSizeEntry$BoldStateEntry) {
            super(0);
            this.$state = colorSizeEntry$BoldStateEntry;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[notifyChangeBoldState] state: " + this.$state;
        }
    }

    /* compiled from: TextVM.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function0<String> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[notifyChangeBoldState] state is same";
        }
    }

    /* compiled from: TextVM.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ int $index;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(int i) {
            super(0);
            this.$index = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[notifyChangeColorIndex] index: " + this.$index;
        }
    }

    /* compiled from: TextVM.kt */
    /* loaded from: classes10.dex */
    public static final class i extends Lambda implements Function0<String> {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[notifyChangeColorIndex] index is same";
        }
    }

    /* compiled from: TextVM.kt */
    /* loaded from: classes10.dex */
    public static final class k extends irk<dee, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ kyl f6547a;

        public k(kyl kyl) {
            this.f6547a = kyl;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(dee dee) {
            dee dee2 = dee;
            Intrinsics.checkNotNullParameter(dee2, BusinessConstants.PARAM_ARG);
            vq5 vq5 = this.f6547a.i;
            if (vq5 != null) {
                vq5.e();
            }
            dee2.onResult(false);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: TextVM.kt */
    /* loaded from: classes10.dex */
    public static final class l extends irk<vq5, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ kyl f6548a;

        public l(kyl kyl) {
            this.f6548a = kyl;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(vq5 vq5) {
            vq5 vq52 = vq5;
            Intrinsics.checkNotNullParameter(vq52, BusinessConstants.PARAM_ARG);
            kg8.c("TextVM", 3, ryl.INSTANCE);
            this.f6548a.i = vq52;
            return Unit.INSTANCE;
        }
    }

    /* compiled from: TextVM.kt */
    /* loaded from: classes10.dex */
    public static final class m extends irk<dyl, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ kyl f6549a;

        /* compiled from: TextVM.kt */
        /* loaded from: classes10.dex */
        public /* synthetic */ class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f6550a;

            static {
                int[] iArr = new int[TextBeanId.values().length];
                try {
                    iArr[TextBeanId.INIT_DATA.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[TextBeanId.BOLD_STATE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[TextBeanId.IS_ADD_BG.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[TextBeanId.COLOR_INDEX.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[TextBeanId.FOCUS_CHANGED.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                f6550a = iArr;
            }
        }

        public m(kyl kyl) {
            this.f6549a = kyl;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(dyl dyl) {
            Pair pair;
            com.oplus.gallery.photoeditor.common.drawable.d dVar;
            ColorSizeEntry$BoldStateEntry colorSizeEntry$BoldStateEntry;
            dyl dyl2 = dyl;
            Intrinsics.checkNotNullParameter(dyl2, BusinessConstants.PARAM_ARG);
            int i = a.f6550a[dyl2.f3477a.ordinal()];
            boolean z = true;
            int i2 = 0;
            kyl kyl = this.f6549a;
            if (i == 1) {
                kyl.getClass();
                kg8.c("TextVM", 3, pyl.INSTANCE);
                k8i<List<sl6>> k8i = kyl.f;
                Application application = kyl.d;
                if (k8i != null) {
                    k8i.a(kw6.o(application, R$array.picture3d_editor_array_doodle_text_state_id_array, R$array.picture3d_editor_array_doodle_text_state_icon_array, R$array.picture3d_editor_array_doodle_text_state_text_array));
                }
                int i3 = R$array.picture3d_editor_array_doodle_brush_color_id_array;
                int i4 = R$array.picture3d_editor_array_doodle_brush_color_icon_array;
                int i5 = R$array.picture3d_editor_array_doodle_brush_color_string_array;
                Lazy lazy = kw6.f6492a;
                ArrayList arrayList = new ArrayList();
                int[] b = ResourceUtils.b(i3, application);
                int[] b2 = ResourceUtils.b(i4, application);
                int[] b3 = ResourceUtils.b(i5, application);
                int min = Math.min(b.length, b2.length);
                for (int i6 = 0; i6 < min; i6++) {
                    arrayList.add(new pya(b[i6], true, true, false, b2[i6], b3[i6]));
                }
                k8i<List<pya>> k8i2 = kyl.g;
                if (k8i2 != null) {
                    k8i2.a(arrayList);
                }
                int[] b4 = ResourceUtils.b(R$array.picture3d_editor_array_doodle_brush_color_id_array, application);
                ArrayList arrayList2 = new ArrayList();
                int length = b4.length;
                while (i2 < length) {
                    int i7 = b4[i2];
                    ColorSizeEntry$ColorEntry colorSizeEntry$ColorEntry = ColorSizeEntry$ColorEntry.WHITE;
                    int i8 = R$color.picture3d_brush_color_white;
                    colorSizeEntry$ColorEntry.setColor(application.getColor(i8));
                    if (i7 == R$id.picture3d_editor_id_doodle_brush_color_red) {
                        pair = new Pair(ColorSizeEntry$ColorEntry.RED, colorSizeEntry$ColorEntry);
                        ((ColorSizeEntry$ColorEntry) pair.getFirst()).setColor(application.getColor(R$color.picture3d_brush_color_red));
                    } else if (i7 == R$id.picture3d_editor_id_doodle_brush_color_orange) {
                        pair = new Pair(ColorSizeEntry$ColorEntry.ORANGE, colorSizeEntry$ColorEntry);
                        ((ColorSizeEntry$ColorEntry) pair.getFirst()).setColor(application.getColor(R$color.picture3d_brush_color_orange));
                    } else if (i7 == R$id.picture3d_editor_id_doodle_brush_color_yellow) {
                        pair = new Pair(ColorSizeEntry$ColorEntry.YELLOW, colorSizeEntry$ColorEntry);
                        ((ColorSizeEntry$ColorEntry) pair.getFirst()).setColor(application.getColor(R$color.picture3d_brush_color_yellow));
                    } else if (i7 == R$id.picture3d_editor_id_doodle_brush_color_green) {
                        pair = new Pair(ColorSizeEntry$ColorEntry.GREEN, colorSizeEntry$ColorEntry);
                        ((ColorSizeEntry$ColorEntry) pair.getFirst()).setColor(application.getColor(R$color.picture3d_brush_color_green));
                    } else if (i7 == R$id.picture3d_editor_id_doodle_brush_color_dark_green) {
                        pair = new Pair(ColorSizeEntry$ColorEntry.DARK_GREEN, colorSizeEntry$ColorEntry);
                        ((ColorSizeEntry$ColorEntry) pair.getFirst()).setColor(application.getColor(R$color.picture3d_brush_color_dark_green));
                    } else if (i7 == R$id.picture3d_editor_id_doodle_brush_color_blue) {
                        pair = new Pair(ColorSizeEntry$ColorEntry.BLUE, colorSizeEntry$ColorEntry);
                        ((ColorSizeEntry$ColorEntry) pair.getFirst()).setColor(application.getColor(R$color.picture3d_brush_color_blue));
                    } else if (i7 == R$id.picture3d_editor_id_doodle_brush_color_dark_blue) {
                        pair = new Pair(ColorSizeEntry$ColorEntry.DARK_BLUE, colorSizeEntry$ColorEntry);
                        ((ColorSizeEntry$ColorEntry) pair.getFirst()).setColor(application.getColor(R$color.picture3d_brush_color_dark_blue));
                    } else if (i7 == R$id.picture3d_editor_id_doodle_brush_color_purple) {
                        pair = new Pair(ColorSizeEntry$ColorEntry.PURPLE, colorSizeEntry$ColorEntry);
                        ((ColorSizeEntry$ColorEntry) pair.getFirst()).setColor(application.getColor(R$color.picture3d_brush_color_purple));
                    } else {
                        colorSizeEntry$ColorEntry.setColor(application.getColor(i8));
                        if (i7 == R$id.picture3d_editor_id_doodle_brush_color_ultramarine_purple) {
                            pair = new Pair(ColorSizeEntry$ColorEntry.ULTRAMARINE_PURPLE, colorSizeEntry$ColorEntry);
                            ((ColorSizeEntry$ColorEntry) pair.getFirst()).setColor(application.getColor(R$color.picture3d_brush_color_ultramarine_purple));
                        } else if (i7 == R$id.picture3d_editor_id_doodle_brush_color_violet) {
                            pair = new Pair(ColorSizeEntry$ColorEntry.PURPLE_GRAY, colorSizeEntry$ColorEntry);
                            ((ColorSizeEntry$ColorEntry) pair.getFirst()).setColor(application.getColor(R$color.picture3d_brush_color_purple_gray));
                        } else if (i7 == R$id.picture3d_editor_id_doodle_brush_color_black) {
                            pair = new Pair(ColorSizeEntry$ColorEntry.BLACK, colorSizeEntry$ColorEntry);
                            ((ColorSizeEntry$ColorEntry) pair.getFirst()).setColor(application.getColor(R$color.picture3d_brush_color_black));
                        } else if (i7 == R$id.picture3d_editor_id_doodle_brush_color_gray) {
                            pair = new Pair(ColorSizeEntry$ColorEntry.GRAY, colorSizeEntry$ColorEntry);
                            ((ColorSizeEntry$ColorEntry) pair.getFirst()).setColor(application.getColor(R$color.picture3d_brush_color_gray));
                        } else if (i7 == R$id.picture3d_editor_id_doodle_brush_color_white) {
                            pair = new Pair(colorSizeEntry$ColorEntry, ColorSizeEntry$ColorEntry.BLACK);
                            ((ColorSizeEntry$ColorEntry) pair.getFirst()).setColor(application.getColor(i8));
                            ((ColorSizeEntry$ColorEntry) pair.getSecond()).setColor(application.getColor(R$color.picture3d_brush_color_black));
                        } else {
                            kg8.H("TextVM", 3, lyl.INSTANCE);
                            pair = null;
                        }
                    }
                    if (pair != null) {
                        arrayList2.add(pair);
                    }
                    i2++;
                }
                kyl.j = arrayList2;
                dyl dyl3 = new dyl(null, null, false, 0, null, 31);
                TextBeanId textBeanId = TextBeanId.INIT_DATA;
                Intrinsics.checkNotNullParameter(textBeanId, "<set-?>");
                dyl3.f3477a = textBeanId;
                kg8.c("TextVM", 3, new qyl(dyl3));
                k8i<dyl> k8i3 = kyl.h;
                if (k8i3 != null) {
                    k8i3.a(dyl3);
                }
            } else if (i == 2) {
                kyl.p(dyl2.b);
            } else if (i == 3) {
                kyl.o(dyl2.c);
            } else if (i == 4) {
                kyl.q(dyl2.d);
            } else if (i != 5) {
                kg8.H("TextVM", 3, new syl(dyl2));
            } else {
                kyl.getClass();
                EditableDrawable editableDrawable = dyl2.e;
                kg8.c("TextVM", 3, new myl(editableDrawable));
                if (editableDrawable != null) {
                    if (editableDrawable.h() == ColorSizeEntry$ColorEntry.TRANSPARENT) {
                        z = false;
                    }
                    kyl.o(z);
                    if (editableDrawable instanceof com.oplus.gallery.photoeditor.common.drawable.d) {
                        dVar = (com.oplus.gallery.photoeditor.common.drawable.d) editableDrawable;
                    } else {
                        dVar = null;
                    }
                    if (dVar != null) {
                        colorSizeEntry$BoldStateEntry = dVar.b0;
                    } else {
                        colorSizeEntry$BoldStateEntry = null;
                    }
                    if (colorSizeEntry$BoldStateEntry == null) {
                        colorSizeEntry$BoldStateEntry = ColorSizeEntry$BoldStateEntry.NORMAL;
                    } else {
                        Intrinsics.checkNotNull(colorSizeEntry$BoldStateEntry);
                    }
                    kyl.p(colorSizeEntry$BoldStateEntry);
                    for (Object obj : kyl.j) {
                        int i9 = i2 + 1;
                        if (i2 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        Pair pair2 = (Pair) obj;
                        if (z) {
                            if (editableDrawable.h() == pair2.getFirst()) {
                                kyl.q(i2);
                            }
                        } else if (editableDrawable.j == pair2.getFirst()) {
                            kyl.q(i2);
                        }
                        i2 = i9;
                    }
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: TextVM.kt */
    /* loaded from: classes10.dex */
    public static final class n extends irk<dee, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ kyl f6551a;

        public n(kyl kyl) {
            this.f6551a = kyl;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(dee dee) {
            dee dee2 = dee;
            Intrinsics.checkNotNullParameter(dee2, BusinessConstants.PARAM_ARG);
            vq5 vq5 = this.f6551a.i;
            if (vq5 != null) {
                vq5.a();
            }
            dee2.onResult(false);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kyl(EditingVM editingVM) {
        super(editingVM);
        Intrinsics.checkNotNullParameter(editingVM, "editingVM");
    }

    public final void o(boolean z) {
        dyl dyl;
        kg8.c("TextVM", 3, new d(z));
        xpa xpa = this.c;
        if (xpa == null || (dyl = (dyl) han.b(xpa, "TextVM/UiState")) == null) {
            dyl = new dyl(null, null, false, 0, null, 31);
        }
        if (dyl.c == z) {
            kg8.H("TextVM", 3, e.INSTANCE);
            return;
        }
        TextBeanId textBeanId = TextBeanId.IS_ADD_BG;
        Intrinsics.checkNotNullParameter(textBeanId, "<set-?>");
        dyl.f3477a = textBeanId;
        dyl.c = z;
        k8i<dyl> k8i = this.h;
        if (k8i != null) {
            k8i.a(dyl);
        }
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onCreate() {
        super.onCreate();
        xpa xpa = this.c;
        if (xpa != null) {
            this.h = xpa.k("TextVM/UiState", this.l);
            this.f = xpa.j(null, "TextVM/MenuItemList");
            this.g = xpa.j(null, "TextVM/ColorItemList");
            xpa.o("TextVM/SetDoodleEventListener", this.m);
            xpa.o("TextVM/GetCurrentColorEntry", this.n);
            xpa.o("TextVM/EmitEmptyRecord", this.o);
            xpa.o("OperatingAction/Undo", this.p);
            xpa.o("OperatingAction/Redo", this.q);
        }
        long currentTimeMillis = System.currentTimeMillis();
        int i2 = wp4.b.d;
        com.oplus.gallery.framework.abilities.editing.sink.a aVar = new com.oplus.gallery.framework.abilities.editing.sink.a(i2, i2, new j(this, currentTimeMillis));
        this.f9810a.b.c(IAvSink.AvSinkType.BITMAP, aVar);
        this.k = aVar;
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onDestroy() {
        super.onDestroy();
        this.i = null;
        xpa xpa = this.c;
        if (xpa != null) {
            han.n(xpa, "TextVM/UiState", this.l, this.h);
            han.p(xpa, "TextVM/MenuItemList", this.f);
            han.p(xpa, "TextVM/ColorItemList", this.g);
            xpa.b("TextVM/SetDoodleEventListener", this.m);
            xpa.b("TextVM/GetCurrentColorEntry", this.n);
            xpa.b("TextVM/EmitEmptyRecord", this.o);
            xpa.b("OperatingAction/Undo", this.p);
            xpa.b("OperatingAction/Redo", this.q);
        }
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onPause() {
        super.onPause();
        xpa xpa = this.c;
        if (xpa != null) {
            xpa.b("OperatingAction/Confirm", this.r);
        }
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onResume() {
        super.onResume();
        xpa xpa = this.c;
        if (xpa != null) {
            xpa.o("OperatingAction/Confirm", this.r);
        }
    }

    public final void p(ColorSizeEntry$BoldStateEntry colorSizeEntry$BoldStateEntry) {
        dyl dyl;
        kg8.c("TextVM", 3, new f(colorSizeEntry$BoldStateEntry));
        xpa xpa = this.c;
        if (xpa == null || (dyl = (dyl) han.b(xpa, "TextVM/UiState")) == null) {
            dyl = new dyl(null, null, false, 0, null, 31);
        }
        if (dyl.b == colorSizeEntry$BoldStateEntry) {
            kg8.H("TextVM", 3, g.INSTANCE);
            return;
        }
        TextBeanId textBeanId = TextBeanId.BOLD_STATE;
        Intrinsics.checkNotNullParameter(textBeanId, "<set-?>");
        dyl.f3477a = textBeanId;
        Intrinsics.checkNotNullParameter(colorSizeEntry$BoldStateEntry, "<set-?>");
        dyl.b = colorSizeEntry$BoldStateEntry;
        k8i<dyl> k8i = this.h;
        if (k8i != null) {
            k8i.a(dyl);
        }
    }

    public final void q(int i2) {
        dyl dyl;
        kg8.c("TextVM", 3, new h(i2));
        xpa xpa = this.c;
        if (xpa == null || (dyl = (dyl) han.b(xpa, "TextVM/UiState")) == null) {
            dyl = new dyl(null, null, false, 0, null, 31);
        }
        if (dyl.d == i2) {
            kg8.H("TextVM", 3, i.INSTANCE);
            return;
        }
        TextBeanId textBeanId = TextBeanId.COLOR_INDEX;
        Intrinsics.checkNotNullParameter(textBeanId, "<set-?>");
        dyl.f3477a = textBeanId;
        dyl.d = i2;
        k8i<dyl> k8i = this.h;
        if (k8i != null) {
            k8i.a(dyl);
        }
    }

    /* compiled from: TextVM.kt */
    @SourceDebugExtension({"SMAP\nTextVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/text/TextVM$onCreate$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,533:1\n1#2:534\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class j extends Lambda implements Function4<Bitmap, Integer, Integer, Integer, Unit> {
        final /* synthetic */ long $start;
        final /* synthetic */ kyl this$0;

        /* compiled from: TextVM.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ long $start;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(long j) {
                super(0);
                this.$start = j;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("[onBitmapReceive] execute delay:");
                long j = this.$start;
                kg8 kg8 = kg8.f6299a;
                return i3c.a(j, sb, " ms");
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(kyl kyl, long j) {
            super(4);
            this.this$0 = kyl;
            this.$start = j;
        }

        public final void invoke(Bitmap bitmap, int i, int i2, int i3) {
            dyl dyl;
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            kg8.c("TextVM", 3, new a(this.$start));
            w42.g(bitmap);
            xpa xpa = this.this$0.c;
            if (xpa == null || (dyl = (dyl) han.b(xpa, "TextVM/UiState")) == null) {
                dyl = new dyl(null, null, false, 0, null, 31);
            }
            TextBeanId textBeanId = TextBeanId.BITMAP_SINK_RECEIVE;
            Intrinsics.checkNotNullParameter(textBeanId, "<set-?>");
            dyl.f3477a = textBeanId;
            k8i<dyl> k8i = this.this$0.h;
            if (k8i != null) {
                k8i.a(dyl);
            }
            kyl kyl = this.this$0;
            com.oplus.gallery.framework.abilities.editing.sink.a aVar = kyl.k;
            if (aVar != null) {
                kyl.f9810a.b.K(IAvSink.AvSinkType.BITMAP, aVar);
            }
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap, Integer num, Integer num2, Integer num3) {
            invoke(bitmap, num.intValue(), num2.intValue(), num3.intValue());
            return Unit.INSTANCE;
        }
    }
}
