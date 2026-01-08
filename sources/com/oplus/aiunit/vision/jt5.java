package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.rn;
import com.oplus.gallery.framework.abilities.download.IDownloadAbility;
import com.oplus.tblplayer.misc.IMediaFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: DownloadManager.kt */
@SourceDebugExtension({"SMAP\nDownloadManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DownloadManager.kt\ncom/oplus/gallery/framework/abilities/download/file/download/DownloadManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,298:1\n1#2:299\n1774#3,4:300\n1774#3,4:304\n1774#3,4:308\n766#3:312\n857#3,2:313\n1963#3,14:315\n766#3:329\n857#3,2:330\n2333#3,14:332\n766#3:346\n857#3,2:347\n2333#3,14:349\n*S KotlinDebug\n*F\n+ 1 DownloadManager.kt\ncom/oplus/gallery/framework/abilities/download/file/download/DownloadManager\n*L\n274#1:300,4\n275#1:304,4\n276#1:308,4\n282#1:312\n282#1:313,2\n284#1:315,14\n288#1:329\n288#1:330,2\n290#1:332,14\n294#1:346\n294#1:347,2\n296#1:349,14\n*E\n"})
/* loaded from: classes9.dex */
public final class jt5 {
    public static volatile int b;

    /* renamed from: a  reason: collision with root package name */
    public static final jt5 f6040a = new jt5();
    public static final LinkedHashMap c = new LinkedHashMap();
    public static final LinkedHashMap d = new LinkedHashMap();
    public static final LinkedHashMap e = new LinkedHashMap();

    /* compiled from: DownloadManager.kt */
    @DebugMetadata(c = "com.oplus.gallery.framework.abilities.download.file.download.DownloadManager$trigger$1", f = "DownloadManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ yt5 $nextTask;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(yt5 yt5, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$nextTask = yt5;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$nextTask, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.$nextTask.d.d();
                kg8.e("DownloadManager", "trigger, task run finish, task=" + this.$nextTask, null);
                jt5 jt5 = jt5.f6040a;
                yt5 yt5 = this.$nextTask;
                synchronized (jt5) {
                    jt5.c.remove(Integer.valueOf(yt5.f12707a));
                }
                jt5.d();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static void b(int i, it5 it5) {
        LinkedHashMap linkedHashMap = c;
        if (linkedHashMap.containsKey(Integer.valueOf(b))) {
            yt5 yt5 = (yt5) linkedHashMap.get(Integer.valueOf(i));
            kg8.e("DownloadManager", "searchTask, runningMap contain, task=" + yt5, null);
            if (yt5 != null) {
                it5.invoke((it5) yt5);
                return;
            }
            return;
        }
        LinkedHashMap linkedHashMap2 = d;
        if (linkedHashMap2.containsKey(Integer.valueOf(i))) {
            yt5 yt52 = (yt5) linkedHashMap2.get(Integer.valueOf(i));
            kg8.e("DownloadManager", "searchTask, waitMap contain, task=" + yt52, null);
            if (yt52 != null) {
                it5.invoke((it5) yt52);
            }
        }
    }

    public static yt5 c(int i) {
        LinkedHashMap linkedHashMap = c;
        if (linkedHashMap.containsKey(Integer.valueOf(b))) {
            return (yt5) linkedHashMap.get(Integer.valueOf(i));
        }
        LinkedHashMap linkedHashMap2 = d;
        if (linkedHashMap2.containsKey(Integer.valueOf(i))) {
            return (yt5) linkedHashMap2.get(Integer.valueOf(i));
        }
        return null;
    }

    public final synchronized Integer a(IDownloadAbility.Priority priority, rn.a aVar, rn rnVar, boolean z) {
        Integer num;
        Object obj;
        boolean z2;
        Intrinsics.checkNotNullParameter(priority, IMediaFormat.KEY_PRIORITY);
        Intrinsics.checkNotNullParameter(rnVar, "template");
        Iterator it = c.values().iterator();
        while (true) {
            num = null;
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (Intrinsics.areEqual(((yt5) obj).d.b(), rnVar.b())) {
                break;
            }
        }
        yt5 yt5 = (yt5) obj;
        boolean z3 = false;
        if (yt5 != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        LinkedHashMap linkedHashMap = e;
        yt5 yt52 = (yt5) linkedHashMap.get(rnVar.b());
        if (yt52 != null) {
            z3 = true;
        }
        kg8.i("DownloadManager", new ht5(rnVar, z, z2, z3), 2);
        if (z || (!z2 && !z3)) {
            if (aVar != null) {
                Intrinsics.checkNotNullParameter(aVar, "loadingListener");
                rnVar.b.add(aVar);
            }
            if (z2) {
                kg8.e("DownloadManager", "enqueue, isNormalRunning merge", null);
                if (yt5 != null) {
                    yt5.a(rnVar, null, null);
                }
                if (yt5 != null) {
                    num = Integer.valueOf(yt5.f12707a);
                }
            } else if (z3) {
                kg8.e("DownloadManager", "enqueue, isWaiting refresh", null);
                if (yt52 != null) {
                    yt52.a(rnVar, priority, Long.valueOf(System.currentTimeMillis()));
                }
                if (yt52 != null) {
                    num = Integer.valueOf(yt52.f12707a);
                }
            } else {
                b++;
                yt5 yt53 = new yt5(b, priority, System.currentTimeMillis(), rnVar);
                d.put(Integer.valueOf(b), yt53);
                linkedHashMap.put(rnVar.b(), yt53);
                kg8.e("DownloadManager", "enqueue, add new task=" + yt53, null);
                d();
                num = Integer.valueOf(b);
            }
            return num;
        }
        kg8.e("DownloadManager", "enqueue, same task already in the queue, return", null);
        return null;
    }

    public final void d() {
        int i;
        yt5 yt5;
        int i2;
        int i3;
        LinkedHashMap linkedHashMap;
        LinkedHashMap linkedHashMap2;
        boolean z;
        boolean z2;
        boolean z3;
        Object obj;
        boolean z4;
        Object obj2;
        boolean z5;
        Object obj3;
        StringBuilder sb = new StringBuilder("trigger, start runningMap=");
        LinkedHashMap linkedHashMap3 = c;
        sb.append(linkedHashMap3.size());
        sb.append(", waitMap=");
        LinkedHashMap linkedHashMap4 = d;
        sb.append(linkedHashMap4.size());
        kg8.e("DownloadManager", sb.toString(), null);
        if (linkedHashMap4.isEmpty()) {
            kg8.e("DownloadManager", "trigger, no wait task", null);
        } else if (linkedHashMap3.size() >= Integer.MAX_VALUE) {
            kg8.e("DownloadManager", "trigger, the number of tasks reaches the upper limit", null);
        } else {
            ArrayList arrayList = new ArrayList();
            Iterator it = linkedHashMap4.values().iterator();
            while (true) {
                boolean z6 = true;
                i = 0;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((yt5) next).b != IDownloadAbility.Priority.FOREGROUND_MAX) {
                    z6 = false;
                }
                if (z6) {
                    arrayList.add(next);
                }
            }
            if (!(!arrayList.isEmpty())) {
                arrayList = null;
            }
            if (arrayList != null) {
                Iterator it2 = arrayList.iterator();
                if (!it2.hasNext()) {
                    obj3 = null;
                } else {
                    obj3 = it2.next();
                    if (it2.hasNext()) {
                        long j = ((yt5) obj3).c;
                        do {
                            Object next2 = it2.next();
                            long j2 = ((yt5) next2).c;
                            if (j < j2) {
                                obj3 = next2;
                                j = j2;
                            }
                        } while (it2.hasNext());
                    }
                }
                yt5 = (yt5) obj3;
            } else {
                yt5 = null;
            }
            if (yt5 == null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj4 : linkedHashMap4.values()) {
                    if (((yt5) obj4).b == IDownloadAbility.Priority.FOREGROUND) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (z5) {
                        arrayList2.add(obj4);
                    }
                }
                if (!(!arrayList2.isEmpty())) {
                    arrayList2 = null;
                }
                if (arrayList2 != null) {
                    Iterator it3 = arrayList2.iterator();
                    if (!it3.hasNext()) {
                        obj2 = null;
                    } else {
                        obj2 = it3.next();
                        if (it3.hasNext()) {
                            long j3 = ((yt5) obj2).c;
                            do {
                                Object next3 = it3.next();
                                long j4 = ((yt5) next3).c;
                                if (j3 > j4) {
                                    obj2 = next3;
                                    j3 = j4;
                                }
                            } while (it3.hasNext());
                        }
                    }
                    yt5 = (yt5) obj2;
                } else {
                    yt5 = null;
                }
                if (yt5 == null) {
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj5 : linkedHashMap4.values()) {
                        if (((yt5) obj5).b == IDownloadAbility.Priority.BACKGROUND) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        if (z4) {
                            arrayList3.add(obj5);
                        }
                    }
                    if (!(!arrayList3.isEmpty())) {
                        arrayList3 = null;
                    }
                    if (arrayList3 != null) {
                        Iterator it4 = arrayList3.iterator();
                        if (!it4.hasNext()) {
                            obj = null;
                        } else {
                            obj = it4.next();
                            if (it4.hasNext()) {
                                long j5 = ((yt5) obj).c;
                                do {
                                    Object next4 = it4.next();
                                    long j6 = ((yt5) next4).c;
                                    if (j5 > j6) {
                                        obj = next4;
                                        j5 = j6;
                                    }
                                } while (it4.hasNext());
                            }
                        }
                        yt5 = (yt5) obj;
                    } else {
                        yt5 = null;
                    }
                }
            }
            StringBuilder sb2 = new StringBuilder("getNextPriorityTask, task=");
            sb2.append(yt5);
            sb2.append(", FOREGROUND_MAX size=");
            Collection<yt5> values = linkedHashMap4.values();
            if (!(values instanceof Collection) || !values.isEmpty()) {
                i2 = 0;
                for (yt5 yt52 : values) {
                    if (yt52.b == IDownloadAbility.Priority.FOREGROUND_MAX) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3 && (i2 = i2 + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            } else {
                i2 = 0;
            }
            sb2.append(i2);
            sb2.append(", FOREGROUND size=");
            Collection<yt5> values2 = linkedHashMap4.values();
            if (!(values2 instanceof Collection) || !values2.isEmpty()) {
                i3 = 0;
                for (yt5 yt53 : values2) {
                    if (yt53.b == IDownloadAbility.Priority.FOREGROUND) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2 && (i3 = i3 + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            } else {
                i3 = 0;
            }
            sb2.append(i3);
            sb2.append(", BACKGROUND size=");
            Collection<yt5> values3 = linkedHashMap4.values();
            if (!(values3 instanceof Collection) || !values3.isEmpty()) {
                int i4 = 0;
                for (yt5 yt54 : values3) {
                    if (yt54.b == IDownloadAbility.Priority.BACKGROUND) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z && (i4 = i4 + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
                i = i4;
            }
            d3c.a(sb2, i, "DownloadManager", null);
            if (yt5 == null) {
                kg8.e("DownloadManager", "trigger, not task waiting", null);
                return;
            }
            synchronized (this) {
                linkedHashMap = d;
                yt5 yt55 = (yt5) linkedHashMap.remove(Integer.valueOf(yt5.f12707a));
                if (yt55 != null) {
                    yt5 yt56 = (yt5) e.remove(yt55.d.b());
                }
                linkedHashMap2 = c;
                linkedHashMap2.put(Integer.valueOf(yt5.f12707a), yt5);
            }
            kg8.e("DownloadManager", "trigger, end runningMap=" + linkedHashMap2.size() + " waitMap=" + linkedHashMap.size() + " nextTask=" + yt5, null);
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new a(yt5, null), 2, null);
        }
    }
}
