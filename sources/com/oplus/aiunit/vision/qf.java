package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.airepair.AIRepairState;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AIRepairStatus.kt */
/* loaded from: classes10.dex */
public final class qf {

    /* compiled from: AIRepairStatus.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f8961a;

        static {
            int[] iArr = new int[AIRepairState.values().length];
            try {
                iArr[AIRepairState.REACH_DAY_LIMIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AIRepairState.ERROR_TIMEOUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AIRepairState.ERROR_SERVICE_BUSY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AIRepairState.ERROR_CONTENT_NOT_SUPPORT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AIRepairState.ERROR_REPAIR_BAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[AIRepairState.ERROR_UNKNOWN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[AIRepairState.ERROR_NETWORK.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f8961a = iArr;
        }
    }

    public static final boolean a(AIRepairState aIRepairState) {
        Intrinsics.checkNotNullParameter(aIRepairState, "<this>");
        switch (a.f8961a[aIRepairState.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                return true;
            default:
                return false;
        }
    }
}
