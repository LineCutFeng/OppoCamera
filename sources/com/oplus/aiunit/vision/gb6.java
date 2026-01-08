package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.video.business.adjust.AdjustBeanId;
import com.oplus.gallery.videoeditorpage.video.business.adjust.EditorAdjustSubUIController;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorAdjustSubUIController.kt */
/* loaded from: classes11.dex */
public final class gb6 extends Lambda implements Function1<jv, Unit> {
    final /* synthetic */ EditorAdjustSubUIController this$0;

    /* compiled from: EditorAdjustSubUIController.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ jv $bean;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(jv jvVar) {
            super(0);
            this.$bean = jvVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[initData]: invalid id :" + this.$bean.f6058a;
        }
    }

    /* compiled from: EditorAdjustSubUIController.kt */
    /* loaded from: classes11.dex */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f4505a;

        static {
            int[] iArr = new int[AdjustBeanId.values().length];
            try {
                iArr[AdjustBeanId.INIT_DATA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AdjustBeanId.UPDATE_ITEM_VIEW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AdjustBeanId.RESTORE_AUTO_ADJUST_BUTTON.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AdjustBeanId.UPDATE_SEEK_BAR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AdjustBeanId.UPDATE_ALL_VIEW.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f4505a = iArr;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gb6(EditorAdjustSubUIController editorAdjustSubUIController) {
        super(1);
        this.this$0 = editorAdjustSubUIController;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:124:0x01a1, code lost:
        if ((r8.s == r8.b.f2097a) == false) goto L_0x01a5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x003f, code lost:
        if ((r8.s == r8.b.f2097a) == false) goto L_0x0043;
     */
    /* JADX WARNING: Removed duplicated region for block: B:110:0x0155  */
    /* JADX WARNING: Removed duplicated region for block: B:144:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:150:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x0081  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x0092  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x00a7  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x00bb  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(com.oplus.aiunit.vision.jv r8) {
        /*
        // Method dump skipped, instructions count: 441
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.gb6.invoke(com.oplus.aiunit.vision.jv):void");
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(jv jvVar) {
        invoke(jvVar);
        return Unit.INSTANCE;
    }
}
