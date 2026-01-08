package com.oplus.aiunit.vision;

import android.text.TextUtils;
import java.io.File;
import java.io.FilenameFilter;

/* compiled from: FileZipper.java */
/* loaded from: classes.dex */
public final class mao implements FilenameFilter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f7101a;

    public mao(String str) {
        this.f7101a = str;
    }

    @Override // java.io.FilenameFilter
    public final boolean accept(File file, String str) {
        boolean z;
        boolean z2;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (str.endsWith(".dog3") || str.endsWith(".dog1") || str.endsWith(".dog2")) {
            z = true;
        } else {
            z = false;
        }
        String str2 = this.f7101a;
        if (TextUtils.isEmpty(str2) || str.startsWith(str2)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z || !z2) {
            return false;
        }
        return true;
    }
}
