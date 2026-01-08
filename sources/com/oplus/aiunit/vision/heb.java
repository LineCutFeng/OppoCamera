package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import java.nio.charset.Charset;
import java.security.MessageDigest;

/* compiled from: Key.java */
/* loaded from: classes5.dex */
public interface heb {

    /* renamed from: a  reason: collision with root package name */
    public static final Charset f5032a = Charset.forName("UTF-8");

    void b(@NonNull MessageDigest messageDigest);

    boolean equals(Object obj);

    int hashCode();
}
