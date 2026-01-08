package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.aihd.AihdStatus;

/* compiled from: AihdStatus.kt */
/* loaded from: classes10.dex */
public final /* synthetic */ class xa0 {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int[] f12027a;

    static {
        int[] iArr = new int[AihdStatus.values().length];
        try {
            iArr[AihdStatus.STATUS_START.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[AihdStatus.STATUS_DOING.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[AihdStatus.STATUS_IDLE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f12027a = iArr;
    }
}
