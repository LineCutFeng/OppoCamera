package com.oplus.aiunit.vision;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* compiled from: FileTypeUtils.kt */
/* loaded from: classes9.dex */
public final class nw7 {

    /* renamed from: a  reason: collision with root package name */
    public static final Regex f7805a = new Regex(".+/(IMG|VID)_\\d{8}_\\d{6}.+");

    @JvmStatic
    public static final boolean a(String str) {
        Intrinsics.checkNotNullParameter(str, "filePath");
        return f7805a.matches(str);
    }
}
