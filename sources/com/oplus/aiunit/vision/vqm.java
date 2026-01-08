package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.transform.RotateOrientation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TransformRecord.kt */
/* loaded from: classes10.dex */
public final class vqm {

    /* compiled from: TransformRecord.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int $horizontalTiltValue;
        final /* synthetic */ boolean $isHorizontalMirror;
        final /* synthetic */ RotateOrientation $rotate;
        final /* synthetic */ Number $rotateOrientation;
        final /* synthetic */ int $ruleAngle;
        final /* synthetic */ int $verticalTiltValue;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Number number, RotateOrientation rotateOrientation, boolean z, int i, int i2, int i3) {
            super(0);
            this.$rotateOrientation = number;
            this.$rotate = rotateOrientation;
            this.$isHorizontalMirror = z;
            this.$ruleAngle = i;
            this.$horizontalTiltValue = i2;
            this.$verticalTiltValue = i3;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[asTransformRecord] rotateOrientation:" + this.$rotateOrientation + ", rotate:" + this.$rotate + ", isHorizontalMirror:" + this.$isHorizontalMirror + ", ruleAngle:" + this.$ruleAngle + ", horizontalTiltValue:" + this.$horizontalTiltValue + ", verticalTiltValue:" + this.$verticalTiltValue;
        }
    }

    /* compiled from: TransformRecord.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[asTransformRecord] isHorizontalMirror is null";
        }
    }

    /* compiled from: TransformRecord.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[asTransformRecord] rotateOrientation is null";
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00e7, code lost:
        if (r3 == r9.getAngle()) goto L_0x00e9;
     */
    /* JADX WARNING: Removed duplicated region for block: B:103:0x0252  */
    /* JADX WARNING: Removed duplicated region for block: B:106:0x0262  */
    /* JADX WARNING: Removed duplicated region for block: B:107:0x0265  */
    /* JADX WARNING: Removed duplicated region for block: B:109:0x0268  */
    /* JADX WARNING: Removed duplicated region for block: B:112:0x027b  */
    /* JADX WARNING: Removed duplicated region for block: B:113:0x027e  */
    /* JADX WARNING: Removed duplicated region for block: B:115:0x0281  */
    /* JADX WARNING: Removed duplicated region for block: B:116:0x0288  */
    /* JADX WARNING: Removed duplicated region for block: B:119:0x0294  */
    /* JADX WARNING: Removed duplicated region for block: B:120:0x0297  */
    /* JADX WARNING: Removed duplicated region for block: B:122:0x029a  */
    /* JADX WARNING: Removed duplicated region for block: B:123:0x02a1  */
    /* JADX WARNING: Removed duplicated region for block: B:126:0x02ae  */
    /* JADX WARNING: Removed duplicated region for block: B:127:0x02b1  */
    /* JADX WARNING: Removed duplicated region for block: B:129:0x02b4  */
    /* JADX WARNING: Removed duplicated region for block: B:130:0x02bb  */
    /* JADX WARNING: Removed duplicated region for block: B:133:0x02c7  */
    /* JADX WARNING: Removed duplicated region for block: B:134:0x02ca  */
    /* JADX WARNING: Removed duplicated region for block: B:136:0x02cd  */
    /* JADX WARNING: Removed duplicated region for block: B:137:0x02d4  */
    /* JADX WARNING: Removed duplicated region for block: B:140:0x02e1  */
    /* JADX WARNING: Removed duplicated region for block: B:141:0x02e4  */
    /* JADX WARNING: Removed duplicated region for block: B:143:0x02e7  */
    /* JADX WARNING: Removed duplicated region for block: B:144:0x02ee  */
    /* JADX WARNING: Removed duplicated region for block: B:147:0x0316  */
    /* JADX WARNING: Removed duplicated region for block: B:148:0x0319  */
    /* JADX WARNING: Removed duplicated region for block: B:150:0x031c  */
    /* JADX WARNING: Removed duplicated region for block: B:151:0x0321  */
    /* JADX WARNING: Removed duplicated region for block: B:154:0x032c  */
    /* JADX WARNING: Removed duplicated region for block: B:155:0x032f  */
    /* JADX WARNING: Removed duplicated region for block: B:157:0x0332  */
    /* JADX WARNING: Removed duplicated region for block: B:158:0x0338  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0095  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0098  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x009c  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x00a3  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00af  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00b2  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00b8  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00cf  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00fa  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x0108  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x0117  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x0125  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x013f  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x0142  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x0145  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x014c  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x016c  */
    /* JADX WARNING: Removed duplicated region for block: B:99:0x0210  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final com.oplus.aiunit.vision.tqm a(com.oplus.aiunit.vision.yde r26) {
        /*
        // Method dump skipped, instructions count: 859
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.vqm.a(com.oplus.aiunit.vision.yde):com.oplus.aiunit.vision.tqm");
    }
}
