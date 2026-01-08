package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Looper;
import com.oplus.breakpad.BreakpadManager;
import com.oplus.breakpad.SceneCrashInfo;
import com.oplus.dmp.sdk.analyzer.timeextractor.detector.AbstractTimeDetector;
import java.io.File;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.Function;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: FeatureUtil.kt */
/* loaded from: classes7.dex */
public final class os7 {
    @JvmStatic
    public static final String a(int i, String str, String str2) {
        String str3;
        Intrinsics.checkNotNullParameter(str, "term");
        Intrinsics.checkNotNullParameter(str2, "entityValue");
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 256 || i == 512 || i == 768 || i == 1024) {
                        return str2;
                    }
                    return str;
                } else if (str2.length() > 4) {
                    String substring = str2.substring(0, 4);
                    Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
                    int parseInt = Integer.parseInt(substring);
                    String substring2 = str2.substring(4, 6);
                    Intrinsics.checkNotNullExpressionValue(substring2, "substring(...)");
                    int parseInt2 = Integer.parseInt(substring2);
                    String substring3 = str2.substring(6);
                    Intrinsics.checkNotNullExpressionValue(substring3, "substring(...)");
                    str3 = parseInt + AbstractTimeDetector.BASE_TIME_RANGE_YEAR + parseInt2 + "月" + Integer.parseInt(substring3) + "日";
                } else if (str2.length() > 2) {
                    String substring4 = str2.substring(0, 2);
                    Intrinsics.checkNotNullExpressionValue(substring4, "substring(...)");
                    int parseInt3 = Integer.parseInt(substring4);
                    String substring5 = str2.substring(2);
                    Intrinsics.checkNotNullExpressionValue(substring5, "substring(...)");
                    str3 = parseInt3 + "月" + Integer.parseInt(substring5) + "日";
                } else {
                    str3 = xj2.b(Integer.parseInt(str2), "日");
                }
            } else if (str2.length() > 2) {
                String substring6 = str2.substring(0, 4);
                Intrinsics.checkNotNullExpressionValue(substring6, "substring(...)");
                int parseInt4 = Integer.parseInt(substring6);
                String substring7 = str2.substring(4);
                Intrinsics.checkNotNullExpressionValue(substring7, "substring(...)");
                str3 = parseInt4 + AbstractTimeDetector.BASE_TIME_RANGE_YEAR + Integer.parseInt(substring7) + "月";
            } else {
                str3 = xj2.b(Integer.parseInt(str2), "月");
            }
            return str3;
        } else if (StringsKt__StringsJVMKt.startsWith$default(str, str2, false, 2, null)) {
            return xj2.b(Integer.parseInt(str2), AbstractTimeDetector.BASE_TIME_RANGE_YEAR);
        } else {
            return str;
        }
    }

    public static final sgd b(Function0 function0, String str, String str2) {
        pg9 pg9;
        boolean z;
        boolean z2;
        List<SceneCrashInfo> list;
        Object obj;
        boolean z3;
        boolean z4;
        Intrinsics.checkNotNullParameter(str, "scene");
        Intrinsics.checkNotNullParameter(str2, "key");
        Intrinsics.checkNotNullParameter(function0, "block");
        zc2 zc2 = zc2.f12928a;
        lb5 lb5 = new lb5(str2);
        pgd pgd = new pgd(function0);
        zc2.getClass();
        Intrinsics.checkNotNullParameter(str, "scene");
        Intrinsics.checkNotNullParameter(lb5, "guardRule");
        Intrinsics.checkNotNullParameter(pgd, "block");
        if (Looper.getMainLooper().isCurrentThread()) {
            pg9 = new pg9(4, pgd.invoke());
        } else {
            if (str2 == null || str2.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                pg9 = new pg9(4, pgd.invoke());
            } else {
                zc2.b();
                Object obj2 = null;
                if (zc2.e == null) {
                    Context context = zt4.f13129a;
                    if (context == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                        context = null;
                    }
                    File[] listFiles = new File(zc2.a(context)).listFiles();
                    if (listFiles != null) {
                        if (listFiles.length == 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        if (!z4) {
                            z3 = false;
                            zc2.e = Boolean.valueOf(!z3);
                            StringBuilder a2 = yxh.a("getSceneCrashesWithLock: scene = ", str, " , hasCrashBefore = ");
                            a2.append(zc2.e);
                            kg8.e("BreakpadMaster", a2.toString(), null);
                        }
                    }
                    z3 = true;
                    zc2.e = Boolean.valueOf(!z3);
                    StringBuilder a2 = yxh.a("getSceneCrashesWithLock: scene = ", str, " , hasCrashBefore = ");
                    a2.append(zc2.e);
                    kg8.e("BreakpadMaster", a2.toString(), null);
                }
                if (Intrinsics.areEqual(zc2.e, Boolean.TRUE)) {
                    Boolean computeIfAbsent = zc2.f.computeIfAbsent(str, new tc2(new yc2(str), 0));
                    Intrinsics.checkNotNullExpressionValue(computeIfAbsent, "computeIfAbsent(...)");
                    z2 = computeIfAbsent.booleanValue();
                } else {
                    z2 = false;
                }
                if (z2) {
                    ReentrantLock reentrantLock = zc2.c;
                    reentrantLock.lock();
                    try {
                        kg8.e("BreakpadMaster", "getSceneCrashesWithLock: with lock , scene = " + str, null);
                        list = zc2.b.computeIfAbsent(str, new Function(new wc2(5184000000L, str)) { // from class: com.oplus.aiunit.vision.vc2

                            /* renamed from: a  reason: collision with root package name */
                            public final /* synthetic */ Function1 f11185a;

                            {
                                this.f11185a = r1;
                            }

                            @Override // java.util.function.Function
                            public final Object apply(Object obj3) {
                                Function1 function1 = this.f11185a;
                                Intrinsics.checkNotNullParameter(function1, "$tmp0");
                                return (List) function1.invoke(obj3);
                            }
                        });
                    } finally {
                        reentrantLock.unlock();
                    }
                } else {
                    list = zc2.b.computeIfAbsent(str, new Function(new wc2(5184000000L, str)) { // from class: com.oplus.aiunit.vision.vc2

                        /* renamed from: a  reason: collision with root package name */
                        public final /* synthetic */ Function1 f11185a;

                        {
                            this.f11185a = r1;
                        }

                        @Override // java.util.function.Function
                        public final Object apply(Object obj3) {
                            Function1 function1 = this.f11185a;
                            Intrinsics.checkNotNullParameter(function1, "$tmp0");
                            return (List) function1.invoke(obj3);
                        }
                    });
                }
                if (!lb5.a(list)) {
                    pg9 = new pg9(1, null);
                } else {
                    try {
                        Result.Companion companion = Result.Companion;
                        BreakpadManager.guardScene(str, str2);
                        obj2 = pgd.invoke();
                        BreakpadManager.unguardScene(str, str2);
                        obj = Result.m99constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                    }
                    if (Result.m102exceptionOrNullimpl(obj) != null) {
                        BreakpadManager.unguardScene(str, str2);
                        pg9 = new pg9(2, obj2);
                    } else {
                        pg9 = new pg9(0, obj2);
                    }
                }
            }
        }
        return new sgd(pg9.b, pg9.f8494a);
    }
}
