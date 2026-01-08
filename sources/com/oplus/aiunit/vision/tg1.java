package com.oplus.aiunit.vision;

import androidx.annotation.WorkerThread;
import com.oplus.gallery.framework.editingability.asset.FrameProvider;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AvAssetManager.kt */
@WorkerThread
@SourceDebugExtension({"SMAP\nAvAssetManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AvAssetManager.kt\ncom/oplus/gallery/framework/editingability/asset/AvAssetManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,158:1\n1#2:159\n1855#3,2:160\n*S KotlinDebug\n*F\n+ 1 AvAssetManager.kt\ncom/oplus/gallery/framework/editingability/asset/AvAssetManager\n*L\n143#1:160,2\n*E\n"})
/* loaded from: classes9.dex */
public final class tg1 {

    /* renamed from: a  reason: collision with root package name */
    public final ah1 f10339a;
    public final ab8 b;

    /* compiled from: AvAssetManager.kt */
    @SourceDebugExtension({"SMAP\nAvAssetManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AvAssetManager.kt\ncom/oplus/gallery/framework/editingability/asset/AvAssetManager$logMemInfo$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,158:1\n1#2:159\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ tg1 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(tg1 tg1) {
            super(0);
            this.this$0 = tg1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[MemInfo] avAsset spaceUsage:");
            int i = 0;
            for (sg1 sg1 : this.this$0.f10339a.d.values()) {
                i += sg1.e();
            }
            sb.append(((float) i) / 1048576.0f);
            return sb.toString();
        }
    }

    public tg1(ah1 ah1, fic fic, xg1 xg1) {
        Intrinsics.checkNotNullParameter(ah1, "context");
        Intrinsics.checkNotNullParameter(fic, "mediaCache");
        Intrinsics.checkNotNullParameter(xg1, "codecManager");
        this.f10339a = ah1;
        this.b = new ab8(ah1.f1927a, xg1);
    }

    public final FrameProvider a(sg1 sg1) {
        Object obj;
        FrameProvider frameProvider;
        Intrinsics.checkNotNullParameter(sg1, "asset");
        ab8 ab8 = this.b;
        synchronized (ab8) {
            Intrinsics.checkNotNullParameter(sg1, "asset");
            Object computeIfAbsent = ab8.d.computeIfAbsent(sg1, new ozc(za8.INSTANCE, 1));
            Intrinsics.checkNotNullExpressionValue(computeIfAbsent, "computeIfAbsent(...)");
            List list = (List) computeIfAbsent;
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (((FrameProvider) obj).f) {
                    break;
                }
            }
            frameProvider = (FrameProvider) obj;
            if (frameProvider != null) {
                frameProvider.f = false;
            } else {
                frameProvider = new FrameProvider(ab8.f1849a, sg1, ab8.b);
                frameProvider.f = false;
                list.add(frameProvider);
                ab8.e++;
                ab8.b();
            }
        }
        return frameProvider;
    }

    public final void b() {
        if (bi8.t()) {
            f96.a(kg8.f6299a, "AvAssetManager", new a(this));
        }
    }
}
