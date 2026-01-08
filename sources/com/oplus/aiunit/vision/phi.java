package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.operating.CheckType;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OperatingExtendDataChecker.kt */
/* loaded from: classes10.dex */
public final class phi {

    /* renamed from: a  reason: collision with root package name */
    public final List<yde> f8510a;
    public final a0k b;
    public final ArrayList<aee> c;

    /* compiled from: OperatingExtendDataChecker.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f8511a;

        static {
            int[] iArr = new int[CheckType.values().length];
            try {
                iArr[CheckType.SUB_EFFECT_CHECK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CheckType.ALL_CHECK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f8511a = iArr;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.util.List<? extends com.oplus.aiunit.vision.yde> */
    /* JADX WARN: Multi-variable type inference failed */
    public phi(List<? extends yde> list, a0k a0k) {
        Intrinsics.checkNotNullParameter(list, "records");
        Intrinsics.checkNotNullParameter(a0k, "sessionProxy");
        this.f8510a = list;
        this.b = a0k;
        this.c = CollectionsKt.arrayListOf(new mgl(a0k));
    }
}
