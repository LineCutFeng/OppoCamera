package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.aigraffiti.AIGraffitiStatus;

/* compiled from: AIGraffitiStatus.kt */
/* loaded from: classes10.dex */
public final /* synthetic */ class ud {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int[] f10757a;

    static {
        int[] iArr = new int[AIGraffitiStatus.values().length];
        try {
            iArr[AIGraffitiStatus.STATUS_START.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[AIGraffitiStatus.STATUS_DOING.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[AIGraffitiStatus.STATUS_IDLE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[AIGraffitiStatus.STATUS_FAIL.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f10757a = iArr;
    }
}
