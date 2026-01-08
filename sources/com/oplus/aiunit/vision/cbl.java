package com.oplus.aiunit.vision;

import androidx.annotation.WorkerThread;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: StickerTrackHelper.kt */
@SourceDebugExtension({"SMAP\nStickerTrackHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StickerTrackHelper.kt\ncom/oplus/gallery/photoeditor/editingvvm/sticker/StickerTrackHelper\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,151:1\n526#2:152\n511#2,6:153\n526#2:159\n511#2,6:160\n76#3:166\n96#3,5:167\n1549#4:172\n1620#4,3:173\n*S KotlinDebug\n*F\n+ 1 StickerTrackHelper.kt\ncom/oplus/gallery/photoeditor/editingvvm/sticker/StickerTrackHelper\n*L\n136#1:152\n136#1:153,6\n137#1:159\n137#1:160,6\n138#1:166\n138#1:167,5\n139#1:172\n139#1:173,3\n*E\n"})
/* loaded from: classes10.dex */
public final class cbl {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f2714a = LazyKt.lazy(a.INSTANCE);

    /* compiled from: StickerTrackHelper.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<ConcurrentHashMap<Integer, x9l>> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ConcurrentHashMap<Integer, x9l> invoke() {
            return new ConcurrentHashMap<>();
        }
    }

    public static void a(String str, @WorkerThread Function1 function1) {
        ynm.c(kom.b, str, "2006025", null, false, function1, 12);
    }
}
