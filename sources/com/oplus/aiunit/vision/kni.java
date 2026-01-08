package com.oplus.aiunit.vision;

import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.text.TextUtils;
import java.io.FileDescriptor;

/* compiled from: RegionDecoder.java */
/* loaded from: classes10.dex */
public abstract class kni {

    /* renamed from: a  reason: collision with root package name */
    public boolean f6395a = true;

    public static uke a(FileDescriptor fileDescriptor) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        try {
            BitmapFactory.decodeFileDescriptor(fileDescriptor, new Rect(), options);
        } catch (Exception e) {
            kg8.m("RegionDecoder", 3, e, new tfh(3));
        }
        if (!c(options.outMimeType)) {
            return null;
        }
        uke uke = new uke(fileDescriptor);
        uke.f6395a = b(options.outMimeType);
        return uke;
    }

    public static boolean b(String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        return !t0d.i(str);
    }

    public static boolean c(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (t0d.k(str) || t0d.l(str) || t0d.o(str) || t0d.i(str)) {
            return true;
        }
        return false;
    }
}
