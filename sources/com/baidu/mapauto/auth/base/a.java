package com.baidu.mapauto.auth.base;

import com.baidu.mapauto.auth.AuthCore;

/* loaded from: classes.dex */
public abstract class a<T> implements c<T> {

    /* renamed from: a  reason: collision with root package name */
    public int f793a;
    public AuthCore.AuthParam b;
    public T c;

    public a(int i, AuthCore.AuthParam authParam, T t) {
        this.f793a = i;
        this.b = authParam;
        this.c = t;
    }
}
