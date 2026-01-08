package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.y11;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SceneLimitUtil.kt */
@SourceDebugExtension({"SMAP\nSceneLimitUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SceneLimitUtil.kt\ncom/oplus/gallery/standard_lib/scene/limit/SceneLimitUtil\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,61:1\n1855#2,2:62\n*S KotlinDebug\n*F\n+ 1 SceneLimitUtil.kt\ncom/oplus/gallery/standard_lib/scene/limit/SceneLimitUtil\n*L\n50#1:62,2\n*E\n"})
/* loaded from: classes10.dex */
public final class mfj {

    /* renamed from: a  reason: collision with root package name */
    public static final String[] f7165a = {y11.f.b()};

    /* compiled from: SceneLimitUtil.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ oge $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(oge oge) {
            super(0);
            this.$it = oge;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "isHighLoadScene = true need to stop service by " + this.$it.b.packageName;
        }
    }

    @JvmStatic
    public static final boolean a(boolean z) {
        Object obj;
        if (z) {
            return false;
        }
        if (!skh.c()) {
            return true;
        }
        try {
            Result.Companion companion = Result.Companion;
            for (oge oge : new mge().a()) {
                if (ArraysKt.contains(f7165a, oge.b.packageName)) {
                    kg8.c("SceneLimitUtil", 3, new a(oge));
                    return true;
                }
            }
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r2 = Result.m102exceptionOrNullimpl(obj);
        if (r2 != null) {
            kg8.l("SceneLimitUtil", 3, "isHighLoadScene error:", r2);
        }
        return false;
    }
}
