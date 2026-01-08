package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.operating.stack.CommandFormat;

/* compiled from: OperatingImporter.kt */
/* loaded from: classes10.dex */
public final /* synthetic */ class vde {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int[] f11203a;

    static {
        int[] iArr = new int[CommandFormat.values().length];
        try {
            iArr[CommandFormat.JSON.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[CommandFormat.XML.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[CommandFormat.PROTOBUF.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f11203a = iArr;
    }
}
