package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.output.OriginFileProcessType;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProjectProcessOriginalFileTask.kt */
/* loaded from: classes10.dex */
public final class c7i extends y4i {
    public final String c = "ProjectProcessOriginalFileTask";

    /* compiled from: ProjectProcessOriginalFileTask.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f2672a;

        static {
            int[] iArr = new int[OriginFileProcessType.values().length];
            try {
                iArr[OriginFileProcessType.RECYCLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f2672a = iArr;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c7i(laj laj) {
        super(laj);
        Intrinsics.checkNotNullParameter(laj, "saveData");
    }

    @Override // com.oplus.aiunit.vision.y4i
    public final OriginFileProcessType c(OriginFileProcessType originFileProcessType) {
        Intrinsics.checkNotNullParameter(originFileProcessType, "inputType");
        if (a.f2672a[originFileProcessType.ordinal()] == 1) {
            return OriginFileProcessType.DELETE;
        }
        return originFileProcessType;
    }

    @Override // com.oplus.aiunit.vision.y4i, com.oplus.aiunit.vision.tka
    public final String getName() {
        return this.c;
    }
}
