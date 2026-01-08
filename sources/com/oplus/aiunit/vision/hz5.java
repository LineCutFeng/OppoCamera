package com.oplus.aiunit.vision;

import android.media.ImageReader;
import android.media.MediaCodec;
import android.os.Handler;
import android.os.Message;
import android.view.ViewGroup;
import com.oplus.gallery.albumsetpage.map.DynamicMapCover;
import com.oplus.gallery.cobox.assets.b;
import com.oplus.gallery.cobox.codec.frameprovider.ContentType;
import com.oplus.gallery.cobox.codec.frameprovider.impl.AbsFrameProviderCtrl;
import com.oplus.gallery.cobox.codec.frameprovider.impl.g;
import com.oplus.gallery.cobox.codec.frameprovider.impl.i;
import com.oplus.gallery.cobox.codec.frameprovider.impl.l;
import com.oplus.gallery.cobox.codec.frameprovider.impl.m;
import com.oplus.gallery.cobox.codec.frameprovider.impl.n;
import com.oplus.tblplayer.misc.IMediaFormat;
import java.util.LinkedList;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class hz5 implements Handler.Callback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5284a;
    public final /* synthetic */ Object b;

    public /* synthetic */ hz5(Object obj, int i) {
        this.f5284a = i;
        this.b = obj;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        jhm jhm;
        long j;
        Integer num;
        int i;
        MediaCodec.BufferInfo bufferInfo;
        switch (this.f5284a) {
            case 0:
                DynamicMapCover dynamicMapCover = (DynamicMapCover) this.b;
                boolean z = DynamicMapCover.p;
                Intrinsics.checkNotNullParameter(dynamicMapCover, "this$0");
                Intrinsics.checkNotNullParameter(message, "it");
                kg8.b("DynamicMapCover", 3, "captureTimeout");
                dynamicMapCover.g = DynamicMapCover.DynamicCoverState.STATE_INIT;
                ViewGroup viewGroup = dynamicMapCover.n;
                if (viewGroup != null) {
                    viewGroup.setVisibility(8);
                }
                dynamicMapCover.f("onCaptureMapRegion timeout, release mapView");
                return true;
            default:
                i iVar = (i) this.b;
                KProperty<Object>[] kPropertyArr = i.K;
                Intrinsics.checkNotNullParameter(iVar, "this$0");
                Intrinsics.checkNotNullParameter(message, "message");
                iVar.getClass();
                int i2 = message.what;
                LinkedList linkedList = iVar.p;
                ReentrantLock reentrantLock = iVar.n;
                String str = iVar.k;
                Handler handler = null;
                b bVar = null;
                if (i2 == 1) {
                    iVar.q(1);
                    reentrantLock.lock();
                    try {
                        g.b bVar2 = (g.b) CollectionsKt.firstOrNull((Iterable<? extends Object>) linkedList);
                        if (bVar2 == null) {
                            jhm = hhm.f5082a;
                        } else {
                            g.b bVar3 = (g.b) CollectionsKt.lastOrNull((Iterable<? extends Object>) linkedList);
                            if (bVar3 == null) {
                                jhm = hhm.f5082a;
                                reentrantLock.unlock();
                            } else {
                                long j2 = bVar2.c.presentationTimeUs;
                                jhm jhm2 = hhm.f5082a;
                                jhm jhm3 = new jhm(new ghm(j2), new ghm(bVar3.c.presentationTimeUs));
                                reentrantLock.unlock();
                                jhm = jhm3;
                            }
                        }
                        if (jhm.isEmpty()) {
                            j = 0;
                        } else {
                            j = jhm.b.u2() - jhm.f5505a.u2();
                        }
                        long j3 = iVar.D;
                        if (j >= j3) {
                            cj.a(str, new pfn(j, iVar));
                        } else {
                            Object a2 = iVar.n().f8046a.a(IMediaFormat.KEY_FRAME_RATE);
                            if (a2 instanceof Integer) {
                                num = (Integer) a2;
                            } else {
                                num = null;
                            }
                            if (num != null) {
                                i = num.intValue();
                            } else {
                                i = -1;
                            }
                            int coerceAtLeast = RangesKt.coerceAtLeast((int) Math.ceil((((double) (j3 - j)) * ((double) i)) / ((double) 1000000)), 1);
                            for (int i3 = 0; i3 < coerceAtLeast; i3++) {
                                reentrantLock.lock();
                                try {
                                    if (!iVar.u.isStarted() || iVar.v != null) {
                                        cj.d(str, null, new n(iVar), 2);
                                    } else {
                                        LinkedList linkedList2 = iVar.o;
                                        if (linkedList2.isEmpty()) {
                                            cj.a(str, wfn.INSTANCE);
                                            reentrantLock.unlock();
                                        } else {
                                            if (iVar.q) {
                                                wkc wkc = iVar.f;
                                                if (wkc == null) {
                                                    Intrinsics.throwUninitializedPropertyAccessException("mediaExtractor");
                                                    wkc = null;
                                                }
                                                if (wkc.a()) {
                                                    cj.e(str, xfn.INSTANCE);
                                                    reentrantLock.unlock();
                                                }
                                            }
                                            g.a aVar = (g.a) linkedList2.poll();
                                            if (aVar == null) {
                                                cj.a(str, yfn.INSTANCE);
                                                reentrantLock.unlock();
                                            } else {
                                                Intrinsics.checkNotNull(aVar);
                                                if (!iVar.h(aVar.f13767a)) {
                                                    linkedList2.add(aVar);
                                                }
                                                reentrantLock.unlock();
                                            }
                                        }
                                    }
                                } finally {
                                }
                            }
                        }
                    } finally {
                    }
                } else if (i2 != 2) {
                    AbsFrameProviderCtrl.a aVar2 = iVar.f13762a;
                    if (i2 == 3) {
                        iVar.q(3);
                        reentrantLock.lock();
                        try {
                            iVar.B++;
                            ehm j4 = iVar.j();
                            cj.a(str, new ufn(j4));
                            Result.Companion companion = Result.Companion;
                            wkc wkc2 = iVar.f;
                            if (wkc2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mediaExtractor");
                                wkc2 = null;
                            }
                            wkc2.f11729a.seekTo(j4.u2(), 0);
                            if (Result.m102exceptionOrNullimpl(Result.m99constructorimpl(Unit.INSTANCE)) != null) {
                                aVar2.c(new b.d(ContentType.VIDEO));
                            } else {
                                MediaCodec mediaCodec = iVar.g;
                                if (mediaCodec == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("mediaCodec");
                                    mediaCodec = null;
                                }
                                mediaCodec.flush();
                                if (Result.m102exceptionOrNullimpl(Result.m99constructorimpl(Unit.INSTANCE)) != null) {
                                    aVar2.c(new b.d(ContentType.VIDEO));
                                } else {
                                    Handler handler2 = iVar.H;
                                    if (handler2 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("decoderHandler");
                                        handler2 = null;
                                    }
                                    iVar.s(handler2, 5, vfn.INSTANCE);
                                    MediaCodec mediaCodec2 = iVar.g;
                                    if (mediaCodec2 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("mediaCodec");
                                        mediaCodec2 = null;
                                    }
                                    mediaCodec2.start();
                                    if (Result.m102exceptionOrNullimpl(Result.m99constructorimpl(Unit.INSTANCE)) != null) {
                                        aVar2.c(new b.d(ContentType.VIDEO));
                                    } else {
                                        iVar.q = false;
                                    }
                                }
                            }
                            Unit unit = Unit.INSTANCE;
                            reentrantLock.unlock();
                            Handler handler3 = iVar.H;
                            if (handler3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("decoderHandler");
                            } else {
                                handler = handler3;
                            }
                            iVar.s(handler, 1, vfn.INSTANCE);
                        } finally {
                        }
                    } else if (i2 == 4) {
                        iVar.q(4);
                        Object obj = message.obj;
                        if (obj instanceof b) {
                            bVar = (b) obj;
                        }
                        if (bVar != null) {
                            aVar2.c(bVar);
                        }
                    } else if (i2 == 5) {
                        iVar.q(5);
                        iVar.i();
                    }
                } else {
                    iVar.q(2);
                    reentrantLock.lock();
                    try {
                        if (iVar.u.isStarted() && iVar.v == null) {
                            if (linkedList.isEmpty()) {
                                cj.a(str, qfn.INSTANCE);
                            } else {
                                if (!iVar.r) {
                                    g.b bVar4 = (g.b) linkedList.peek();
                                    if (!(bVar4 == null || (bufferInfo = bVar4.c) == null)) {
                                        iVar.s = bufferInfo.presentationTimeUs;
                                    }
                                    cj.a(str, new rfn(iVar));
                                    iVar.r = true;
                                }
                                while (true) {
                                    if (!linkedList.isEmpty()) {
                                        g.b bVar5 = (g.b) linkedList.peek();
                                        if (bVar5 == null) {
                                            cj.a(str, sfn.INSTANCE);
                                        } else {
                                            Intrinsics.checkNotNull(bVar5);
                                            long j5 = bVar5.c.presentationTimeUs;
                                            jhm jhm4 = hhm.f5082a;
                                            ghm ghm = new ghm(j5);
                                            if (ghm.compareTo(iVar.j().Q(iVar.s)) <= 0) {
                                                ReentrantLock reentrantLock2 = iVar.w;
                                                reentrantLock2.lock();
                                                int size = iVar.y.size();
                                                ImageReader imageReader = iVar.F;
                                                if (imageReader == null) {
                                                    Intrinsics.throwUninitializedPropertyAccessException("imageReader");
                                                    imageReader = null;
                                                }
                                                if (size >= imageReader.getMaxImages()) {
                                                    g.b bVar6 = (g.b) linkedList.poll();
                                                    if (bVar6 != null) {
                                                        Intrinsics.checkNotNull(bVar6);
                                                        cj.a("VideoFrameProviderImpl", new m(bVar6));
                                                        iVar.p(bVar6.f13768a);
                                                        Unit unit2 = Unit.INSTANCE;
                                                    }
                                                } else {
                                                    iVar.t = ghm;
                                                    g.b bVar7 = (g.b) linkedList.poll();
                                                    if (bVar7 != null) {
                                                        Intrinsics.checkNotNull(bVar7);
                                                        iVar.r(bVar7);
                                                        Unit unit3 = Unit.INSTANCE;
                                                    }
                                                }
                                                reentrantLock2.unlock();
                                            }
                                        }
                                    }
                                }
                                Unit unit4 = Unit.INSTANCE;
                            }
                        }
                        cj.d(str, null, new l(iVar), 2);
                        Unit unit4 = Unit.INSTANCE;
                    } finally {
                    }
                }
                return true;
        }
    }
}
