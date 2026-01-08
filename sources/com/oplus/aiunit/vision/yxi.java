package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.videoeditorpage.resource.manager.CaptionFontResourceManager;
import com.oplus.gallery.videoeditorpage.resource.manager.CaptionStyleResourceManager;
import com.oplus.gallery.videoeditorpage.resource.manager.SongResourceManager;
import com.oplus.gallery.videoeditorpage.resource.manager.TransitionResourceManager;
import com.oplus.gallery.videoeditorpage.resource.room.bean.Item;
import com.oplus.gallery.videoeditorpage.video.business.music.a;
import com.oplus.gallery.videoeditorpage.video.business.transition.b;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ResourceLoader.kt */
@SourceDebugExtension({"SMAP\nResourceLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResourceLoader.kt\ncom/oplus/gallery/videoeditorpage/video/controler/ResourceLoader\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,221:1\n314#2,11:222\n314#2,11:233\n314#2,11:244\n1855#3,2:255\n1855#3,2:257\n*S KotlinDebug\n*F\n+ 1 ResourceLoader.kt\ncom/oplus/gallery/videoeditorpage/video/controler/ResourceLoader\n*L\n150#1:222,11\n159#1:233,11\n168#1:244,11\n209#1:255,2\n214#1:257,2\n*E\n"})
/* loaded from: classes11.dex */
public final class yxi {

    /* renamed from: a  reason: collision with root package name */
    public final Context f12760a;
    public final TransitionResourceManager b;
    public final Map<Class<? extends ee6<?>>, List<bv1<? extends Item>>> c;
    public final List<TransitionResourceManager> d;

    public yxi(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f12760a = context;
        TransitionResourceManager transitionResourceManager = new TransitionResourceManager(context);
        this.b = transitionResourceManager;
        this.c = MapsKt.mapOf(TuplesKt.to(b.class, CollectionsKt.listOf(transitionResourceManager)), TuplesKt.to(a.class, CollectionsKt.listOf(new SongResourceManager(context))), TuplesKt.to(pf6.class, CollectionsKt.listOf((Object[]) new bv1[]{new CaptionStyleResourceManager(context, null, 2, null), new CaptionFontResourceManager(context, null, 2, null)})));
        this.d = CollectionsKt.listOf(transitionResourceManager);
    }
}
