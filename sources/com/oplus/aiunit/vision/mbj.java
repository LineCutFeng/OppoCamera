package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.output.SaveType;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SaveFileTaskFactory.kt */
/* loaded from: classes10.dex */
public final class mbj extends Lambda implements Function0<jv1> {
    final /* synthetic */ laj $saveData;
    final /* synthetic */ SaveType $saveType;

    /* compiled from: SaveFileTaskFactory.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f7108a;

        static {
            int[] iArr = new int[SaveType.values().length];
            try {
                iArr[SaveType.NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SaveType.OLIVE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SaveType.PARAMETRIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SaveType.RECOVERY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[SaveType.OLIVE_PARAMETRIC.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[SaveType.OLIVE_EXPORT_IMAGE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f7108a = iArr;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mbj(SaveType saveType, laj laj) {
        super(0);
        this.$saveType = saveType;
        this.$saveData = laj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final jv1 invoke() {
        jv1 jv1;
        switch (a.f7108a[this.$saveType.ordinal()]) {
            case 1:
                jv1 = new ild(this.$saveData);
                break;
            case 2:
                jv1 = new jzd(this.$saveData);
                break;
            case 3:
                jv1 = new nse(this.$saveData);
                break;
            case 4:
                jv1 = new nii(this.$saveData);
                break;
            case 5:
                jv1 = new w0e(this.$saveData);
                break;
            case 6:
                jv1 = new wzd(this.$saveData);
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        kg8.e("SaveFileTaskFactory", "createTask, task=" + jv1.getName(), null);
        return jv1;
    }
}
