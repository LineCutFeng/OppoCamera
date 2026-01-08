package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import com.thundersoft.security.ContainerManager;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ContainerManagerUtils.kt */
/* loaded from: classes9.dex */
public final class as4 {

    /* renamed from: a  reason: collision with root package name */
    public static volatile ContainerManager f2055a;

    @JvmStatic
    @SuppressLint({"WrongConstant"})
    public static final ContainerManager a() {
        if (f2055a == null) {
            synchronized (ContainerManager.class) {
                if (f2055a == null) {
                    Object systemService = zt4.a().getSystemService(TtmlNode.RUBY_CONTAINER);
                    Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type com.thundersoft.security.ContainerManager");
                    f2055a = (ContainerManager) systemService;
                }
                Unit unit = Unit.INSTANCE;
            }
        }
        return f2055a;
    }

    @JvmStatic
    public static final boolean b() {
        Object obj;
        ContainerManager a2;
        try {
            Result.Companion companion = Result.Companion;
            a2 = a();
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (a2 != null) {
            return a2.isCurrentContainerUser();
        }
        kg8.K("ContainerManagerUtils", "isCurrentContainerUser, init ContainerManager failed,containerManager is null.", null);
        obj = Result.m99constructorimpl(Unit.INSTANCE);
        Throwable r1 = Result.m102exceptionOrNullimpl(obj);
        if (r1 == null) {
            return false;
        }
        kg8.o("ContainerManagerUtils", "isCurrentContainerUser, can not find class ContainerManager:" + r1, null);
        return false;
    }
}
