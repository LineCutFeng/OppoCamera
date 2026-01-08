package com.oplus.gallery.framework.abilities.hardware.hdr;

import android.os.Message;
import android.util.SparseArray;
import android.view.SurfaceControl;
import androidx.core.app.NotificationCompat;
import com.android.providers.downloads.Downloads;
import com.oplus.aiunit.vision.a6a;
import com.oplus.aiunit.vision.ebd;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.o7l;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.ux6;
import com.oplus.aiunit.vision.xe2;
import com.oplus.aiunit.vision.xzb;
import com.oplus.aiunit.vision.y41;
import com.oplus.aiunit.vision.ze2;
import com.oplus.gallery.framework.abilities.hardware.IScreen;
import com.oplus.gallery.framework.abilities.hardware.hdr.b;
import com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.apache.commons.io.FilenameUtils;

/* compiled from: MultiBrightenAreaStateMachine.kt */
/* loaded from: classes9.dex */
public final class MultiBrightenAreaStateMachine extends b {
    public final int f;
    public final Function2<IScreen.BrightenScene, Integer, List<xe2>> g;
    public final ze2 h;
    public final a6a i;
    public IBrightenSession.ChannelState j = IBrightenSession.ChannelState.INITIAL;
    public final a k;
    public final e l;
    public final f m;
    public final g n;
    public final d o;
    public final b p;
    public final c q;

    /* compiled from: MultiBrightenAreaStateMachine.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u001b\b\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001c¨\u0006\u001d"}, d2 = {"Lcom/oplus/gallery/framework/abilities/hardware/hdr/MultiBrightenAreaStateMachine$BrightenMessage;", "", "", "what", "I", "getWhat", "()I", "<init>", "(Ljava/lang/String;II)V", "Companion", com.baidu.mapauto.auth.net.a.b, "COMMON_DEFAULT", "PREVIEW_ENTER_SESSION_OPEN", "PREVIEW_ENTER_SESSION_CLOSE", "PREVIEW_EXIT_SESSION_OPEN", "PREVIEW_EXIT_SESSION_CLOSE", "PHOTO_SESSION_OPEN", "PHOTO_SESSION_CLOSE", "PHOTO_START_PRESENT", "PHOTO_STOP_PRESENT", "PHOTO_START_RECYCLE", "PHOTO_STOP_RECYCLE", "PHOTO_START_INVALIDATE", "PHOTO_STOP_INVALIDATE", "PHOTO_SHOW_THUMBNAIL", "PHOTO_FOCUS_CHANGED", "PHOTO_THUMBNAIL_SESSION_OPEN", "ENTER_EDIT_PAGE", "EXIT_EDIT_PAGE", "hardwareability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
    @SourceDebugExtension({"SMAP\nMultiBrightenAreaStateMachine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiBrightenAreaStateMachine.kt\ncom/oplus/gallery/framework/abilities/hardware/hdr/MultiBrightenAreaStateMachine$BrightenMessage\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,804:1\n13309#2,2:805\n*S KotlinDebug\n*F\n+ 1 MultiBrightenAreaStateMachine.kt\ncom/oplus/gallery/framework/abilities/hardware/hdr/MultiBrightenAreaStateMachine$BrightenMessage\n*L\n776#1:805,2\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class BrightenMessage extends Enum<BrightenMessage> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ BrightenMessage[] $VALUES;
        private static final SparseArray<BrightenMessage> messageArray;
        private final int what;
        public static final BrightenMessage COMMON_DEFAULT = new BrightenMessage("COMMON_DEFAULT", 0, 0);
        public static final BrightenMessage PREVIEW_ENTER_SESSION_OPEN = new BrightenMessage("PREVIEW_ENTER_SESSION_OPEN", 1, 1001);
        public static final BrightenMessage PREVIEW_ENTER_SESSION_CLOSE = new BrightenMessage("PREVIEW_ENTER_SESSION_CLOSE", 2, 1002);
        public static final BrightenMessage PREVIEW_EXIT_SESSION_OPEN = new BrightenMessage("PREVIEW_EXIT_SESSION_OPEN", 3, 2001);
        public static final BrightenMessage PREVIEW_EXIT_SESSION_CLOSE = new BrightenMessage("PREVIEW_EXIT_SESSION_CLOSE", 4, 2002);
        public static final BrightenMessage PHOTO_SESSION_OPEN = new BrightenMessage("PHOTO_SESSION_OPEN", 5, 3001);
        public static final BrightenMessage PHOTO_SESSION_CLOSE = new BrightenMessage("PHOTO_SESSION_CLOSE", 6, 3002);
        public static final BrightenMessage PHOTO_START_PRESENT = new BrightenMessage("PHOTO_START_PRESENT", 7, 3003);
        public static final BrightenMessage PHOTO_STOP_PRESENT = new BrightenMessage("PHOTO_STOP_PRESENT", 8, 3004);
        public static final BrightenMessage PHOTO_START_RECYCLE = new BrightenMessage("PHOTO_START_RECYCLE", 9, 3005);
        public static final BrightenMessage PHOTO_STOP_RECYCLE = new BrightenMessage("PHOTO_STOP_RECYCLE", 10, 3006);
        public static final BrightenMessage PHOTO_START_INVALIDATE = new BrightenMessage("PHOTO_START_INVALIDATE", 11, 3007);
        public static final BrightenMessage PHOTO_STOP_INVALIDATE = new BrightenMessage("PHOTO_STOP_INVALIDATE", 12, 3008);
        public static final BrightenMessage PHOTO_SHOW_THUMBNAIL = new BrightenMessage("PHOTO_SHOW_THUMBNAIL", 13, 3009);
        public static final BrightenMessage PHOTO_FOCUS_CHANGED = new BrightenMessage("PHOTO_FOCUS_CHANGED", 14, 3010);
        public static final BrightenMessage PHOTO_THUMBNAIL_SESSION_OPEN = new BrightenMessage("PHOTO_THUMBNAIL_SESSION_OPEN", 15, 3011);
        public static final BrightenMessage ENTER_EDIT_PAGE = new BrightenMessage("ENTER_EDIT_PAGE", 16, 3012);
        public static final BrightenMessage EXIT_EDIT_PAGE = new BrightenMessage("EXIT_EDIT_PAGE", 17, 3013);
        public static final a Companion = new a();

        /* compiled from: MultiBrightenAreaStateMachine.kt */
        /* loaded from: classes9.dex */
        public static final class a {
        }

        private static final /* synthetic */ BrightenMessage[] $values() {
            return new BrightenMessage[]{COMMON_DEFAULT, PREVIEW_ENTER_SESSION_OPEN, PREVIEW_ENTER_SESSION_CLOSE, PREVIEW_EXIT_SESSION_OPEN, PREVIEW_EXIT_SESSION_CLOSE, PHOTO_SESSION_OPEN, PHOTO_SESSION_CLOSE, PHOTO_START_PRESENT, PHOTO_STOP_PRESENT, PHOTO_START_RECYCLE, PHOTO_STOP_RECYCLE, PHOTO_START_INVALIDATE, PHOTO_STOP_INVALIDATE, PHOTO_SHOW_THUMBNAIL, PHOTO_FOCUS_CHANGED, PHOTO_THUMBNAIL_SESSION_OPEN, ENTER_EDIT_PAGE, EXIT_EDIT_PAGE};
        }

        static {
            BrightenMessage[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
            SparseArray<BrightenMessage> sparseArray = new SparseArray<>();
            BrightenMessage[] values = values();
            for (BrightenMessage brightenMessage : values) {
                sparseArray.put(brightenMessage.what, brightenMessage);
            }
            messageArray = sparseArray;
        }

        private BrightenMessage(String str, int i, int i2) {
            this.what = i2;
        }

        @JvmStatic
        public static final BrightenMessage getBrightenMessage$hardwareability_opporealmeDeviceallDomesticApilevelallRelease(int i) {
            Companion.getClass();
            return (BrightenMessage) messageArray.get(i, COMMON_DEFAULT);
        }

        public static EnumEntries<BrightenMessage> getEntries() {
            return $ENTRIES;
        }

        public static BrightenMessage valueOf(String str) {
            return (BrightenMessage) Enum.valueOf(BrightenMessage.class, str);
        }

        public static BrightenMessage[] values() {
            return (BrightenMessage[]) $VALUES.clone();
        }

        public final int getWhat() {
            return this.what;
        }
    }

    /* compiled from: MultiBrightenAreaStateMachine.kt */
    /* loaded from: classes9.dex */
    public final class a extends b.a {
        public final /* synthetic */ MultiBrightenAreaStateMachine d;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(MultiBrightenAreaStateMachine multiBrightenAreaStateMachine) {
            super(multiBrightenAreaStateMachine, "Idle");
            Intrinsics.checkNotNullParameter("Idle", "stateName");
            this.d = multiBrightenAreaStateMachine;
        }

        @Override // com.oplus.gallery.framework.abilities.hardware.hdr.b.a, com.oplus.aiunit.vision.k7l
        public final void a() {
            super.a();
            this.d.j = IBrightenSession.ChannelState.INITIAL;
        }

        @Override // com.oplus.gallery.framework.abilities.hardware.hdr.b.a, com.oplus.aiunit.vision.k7l
        public final boolean c(Message message) {
            Intrinsics.checkNotNullParameter(message, NotificationCompat.CATEGORY_MESSAGE);
            MultiBrightenAreaStateMachine multiBrightenAreaStateMachine = this.d;
            multiBrightenAreaStateMachine.h(message, this);
            int i = message.what;
            xe2 xe2 = null;
            if (i == BrightenMessage.PREVIEW_ENTER_SESSION_OPEN.getWhat()) {
                Object obj = message.obj;
                if (obj instanceof xe2) {
                    xe2 = (xe2) obj;
                }
                e eVar = multiBrightenAreaStateMachine.l;
                eVar.d = xe2;
                multiBrightenAreaStateMachine.g(eVar);
                return true;
            }
            BrightenMessage brightenMessage = BrightenMessage.PHOTO_START_PRESENT;
            if (i == brightenMessage.getWhat()) {
                if (Intrinsics.areEqual(multiBrightenAreaStateMachine.c(), multiBrightenAreaStateMachine.k)) {
                    kg8.A("MultiBrightenAreaStateMachine", "Receive PHOTO_START_PRESENT in IdleState state, defer to next state.");
                    multiBrightenAreaStateMachine.b(message);
                    return true;
                }
                kg8.A("MultiBrightenAreaStateMachine", "Receive PHOTO_START_PRESENT in " + multiBrightenAreaStateMachine.c().getName() + " state, will do nothing.");
                return true;
            } else if (i == BrightenMessage.PHOTO_STOP_PRESENT.getWhat()) {
                int what = brightenMessage.getWhat();
                Object obj2 = message.obj;
                o7l.c cVar = multiBrightenAreaStateMachine.b;
                int i2 = 0;
                if (cVar != null) {
                    Iterator<Message> it = cVar.q.iterator();
                    while (it.hasNext()) {
                        Message next = it.next();
                        if (next.what == what && obj2 == next.obj) {
                            it.remove();
                            i2++;
                        }
                    }
                }
                if (i2 <= 0) {
                    return true;
                }
                kg8.A("MultiBrightenAreaStateMachine", "There's deferred PHOTO_START_PRESENT message now, and remove " + i2);
                return true;
            } else {
                super.c(message);
                StringBuilder sb = new StringBuilder("Message ");
                BrightenMessage.a aVar = BrightenMessage.Companion;
                int i3 = message.what;
                aVar.getClass();
                sb.append((BrightenMessage) BrightenMessage.messageArray.get(i3, BrightenMessage.COMMON_DEFAULT));
                sb.append(" handled by idle, and do nothing.");
                kg8.o("MultiBrightenAreaStateMachine", sb.toString(), null);
                return true;
            }
        }
    }

    /* compiled from: MultiBrightenAreaStateMachine.kt */
    /* loaded from: classes9.dex */
    public final class b extends b.a {
        public xe2 d;
        public final /* synthetic */ MultiBrightenAreaStateMachine e;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(MultiBrightenAreaStateMachine multiBrightenAreaStateMachine) {
            super(multiBrightenAreaStateMachine, "PhotoInvalidateState");
            Intrinsics.checkNotNullParameter("PhotoInvalidateState", "stateName");
            this.e = multiBrightenAreaStateMachine;
        }

        @Override // com.oplus.gallery.framework.abilities.hardware.hdr.b.a, com.oplus.aiunit.vision.k7l
        public final void a() {
            super.a();
            IBrightenSession.ChannelState channelState = IBrightenSession.ChannelState.INVALIDATING;
            MultiBrightenAreaStateMachine multiBrightenAreaStateMachine = this.e;
            multiBrightenAreaStateMachine.j = channelState;
            multiBrightenAreaStateMachine.i.g(multiBrightenAreaStateMachine.f, channelState);
        }

        @Override // com.oplus.gallery.framework.abilities.hardware.hdr.b.a, com.oplus.aiunit.vision.k7l
        public final boolean c(Message message) {
            Intrinsics.checkNotNullParameter(message, NotificationCompat.CATEGORY_MESSAGE);
            MultiBrightenAreaStateMachine multiBrightenAreaStateMachine = this.e;
            multiBrightenAreaStateMachine.h(message, this);
            int i = message.what;
            int what = BrightenMessage.PHOTO_START_PRESENT.getWhat();
            d dVar = multiBrightenAreaStateMachine.o;
            if (i == what) {
                dVar.e = this.d;
                this.d = null;
                multiBrightenAreaStateMachine.b(message);
                multiBrightenAreaStateMachine.g(dVar);
                return true;
            } else if (i == BrightenMessage.PHOTO_STOP_PRESENT.getWhat()) {
                multiBrightenAreaStateMachine.b(Message.obtain(multiBrightenAreaStateMachine.b, BrightenMessage.PHOTO_SHOW_THUMBNAIL.getWhat(), this.d));
                multiBrightenAreaStateMachine.g(multiBrightenAreaStateMachine.n);
                this.d = null;
                return false;
            } else if (i == BrightenMessage.PHOTO_STOP_INVALIDATE.getWhat()) {
                multiBrightenAreaStateMachine.g(dVar);
                return true;
            } else if (i == BrightenMessage.PHOTO_START_INVALIDATE.getWhat()) {
                return true;
            } else {
                if (i == BrightenMessage.PHOTO_FOCUS_CHANGED.getWhat()) {
                    kg8.A("MultiBrightenAreaStateMachine", "Focus changed, the current session " + this.d + " should not be inherited.");
                    xe2 xe2 = this.d;
                    if (xe2 != null) {
                        ux6 ux6 = new ux6(0);
                        ux6.b();
                        IBrightenSession.a.a(xe2, ux6, null, 6);
                    }
                    xe2 xe22 = this.d;
                    if (xe22 != null) {
                        xe22.reset();
                    }
                    xe2 xe23 = this.d;
                    if (xe23 != null) {
                        xe23.close();
                    }
                    this.d = null;
                    return true;
                }
                super.c(message);
                return false;
            }
        }
    }

    /* compiled from: MultiBrightenAreaStateMachine.kt */
    /* loaded from: classes9.dex */
    public final class c extends b.a {
        public xe2 d;
        public final /* synthetic */ MultiBrightenAreaStateMachine e;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(MultiBrightenAreaStateMachine multiBrightenAreaStateMachine) {
            super(multiBrightenAreaStateMachine, "PhotoRecycleState");
            Intrinsics.checkNotNullParameter("PhotoRecycleState", "stateName");
            this.e = multiBrightenAreaStateMachine;
        }

        @Override // com.oplus.gallery.framework.abilities.hardware.hdr.b.a, com.oplus.aiunit.vision.k7l
        public final void a() {
            super.a();
            IBrightenSession.ChannelState channelState = IBrightenSession.ChannelState.RECYCLING;
            MultiBrightenAreaStateMachine multiBrightenAreaStateMachine = this.e;
            multiBrightenAreaStateMachine.j = channelState;
            int what = BrightenMessage.PHOTO_STOP_RECYCLE.getWhat();
            o7l.c cVar = multiBrightenAreaStateMachine.b;
            if (cVar != null) {
                cVar.sendMessageDelayed(Message.obtain(cVar, what), 2000);
            }
        }

        @Override // com.oplus.gallery.framework.abilities.hardware.hdr.b.a, com.oplus.aiunit.vision.k7l
        public final void b() {
            super.b();
            this.d = null;
        }

        @Override // com.oplus.gallery.framework.abilities.hardware.hdr.b.a, com.oplus.aiunit.vision.k7l
        public final boolean c(Message message) {
            xe2 xe2;
            Intrinsics.checkNotNullParameter(message, NotificationCompat.CATEGORY_MESSAGE);
            MultiBrightenAreaStateMachine multiBrightenAreaStateMachine = this.e;
            multiBrightenAreaStateMachine.h(message, this);
            int i = message.what;
            BrightenMessage brightenMessage = BrightenMessage.PHOTO_START_PRESENT;
            boolean z = false;
            if (i == brightenMessage.getWhat()) {
                Object obj = message.obj;
                if (obj instanceof xe2) {
                    xe2 = (xe2) obj;
                } else {
                    xe2 = null;
                }
                this.d = xe2;
                BrightenMessage brightenMessage2 = BrightenMessage.PHOTO_STOP_RECYCLE;
                int what = brightenMessage2.getWhat();
                o7l.c cVar = multiBrightenAreaStateMachine.b;
                if (cVar != null) {
                    z = cVar.hasMessages(what);
                }
                if (z) {
                    int what2 = brightenMessage2.getWhat();
                    o7l.c cVar2 = multiBrightenAreaStateMachine.b;
                    if (cVar2 != null) {
                        cVar2.removeMessages(what2);
                    }
                    int what3 = brightenMessage2.getWhat();
                    o7l.c cVar3 = multiBrightenAreaStateMachine.b;
                    if (cVar3 != null) {
                        cVar3.sendMessageDelayed(Message.obtain(cVar3, what3), 1000);
                    }
                }
                IBrightenSession.ChannelState channelState = multiBrightenAreaStateMachine.j;
                if (channelState == IBrightenSession.ChannelState.RECYCLING) {
                    multiBrightenAreaStateMachine.i.g(multiBrightenAreaStateMachine.f, channelState);
                } else {
                    kg8.e("MultiBrightenAreaStateMachine", "Session start presented, channelState: " + multiBrightenAreaStateMachine.j + FilenameUtils.EXTENSION_SEPARATOR, null);
                }
                MultiBrightenAreaStateMachine.i(multiBrightenAreaStateMachine, brightenMessage.getWhat());
                multiBrightenAreaStateMachine.b(message);
                return true;
            }
            BrightenMessage brightenMessage3 = BrightenMessage.PHOTO_STOP_RECYCLE;
            if (i == brightenMessage3.getWhat()) {
                multiBrightenAreaStateMachine.g(multiBrightenAreaStateMachine.o);
                return true;
            } else if (i == BrightenMessage.PHOTO_START_INVALIDATE.getWhat()) {
                int what4 = brightenMessage3.getWhat();
                o7l.c cVar4 = multiBrightenAreaStateMachine.b;
                if (cVar4 != null) {
                    cVar4.removeMessages(what4);
                }
                MultiBrightenAreaStateMachine.i(multiBrightenAreaStateMachine, brightenMessage.getWhat());
                kg8.e("MultiBrightenAreaStateMachine", "PhotoRecycleState receive PHOTO_START_INVALIDATE, need clear the messages.", null);
                return false;
            } else {
                super.c(message);
                return false;
            }
        }
    }

    /* compiled from: MultiBrightenAreaStateMachine.kt */
    @SourceDebugExtension({"SMAP\nMultiBrightenAreaStateMachine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiBrightenAreaStateMachine.kt\ncom/oplus/gallery/framework/abilities/hardware/hdr/MultiBrightenAreaStateMachine$PhotoState\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,804:1\n1855#2,2:805\n1855#2,2:807\n*S KotlinDebug\n*F\n+ 1 MultiBrightenAreaStateMachine.kt\ncom/oplus/gallery/framework/abilities/hardware/hdr/MultiBrightenAreaStateMachine$PhotoState\n*L\n453#1:805,2\n499#1:807,2\n*E\n"})
    /* loaded from: classes9.dex */
    public final class d extends b.a {
        public xe2 d;
        public xe2 e;
        public final Mutex f;
        public final /* synthetic */ MultiBrightenAreaStateMachine g;

        /* compiled from: MultiBrightenAreaStateMachine.kt */
        /* loaded from: classes9.dex */
        public /* synthetic */ class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f14152a;

            static {
                int[] iArr = new int[IBrightenSession.ChannelState.values().length];
                try {
                    iArr[IBrightenSession.ChannelState.PRE_ACTIVE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[IBrightenSession.ChannelState.THUMBNAIL.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[IBrightenSession.ChannelState.INVALIDATING.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[IBrightenSession.ChannelState.RECYCLING.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                f14152a = iArr;
            }
        }

        /* compiled from: MultiBrightenAreaStateMachine.kt */
        @DebugMetadata(c = "com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine$PhotoState$processMessage$1", f = "MultiBrightenAreaStateMachine.kt", i = {0, 1, 2}, l = {810, 545, 546}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$0", "L$0"})
        @SourceDebugExtension({"SMAP\nMultiBrightenAreaStateMachine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiBrightenAreaStateMachine.kt\ncom/oplus/gallery/framework/abilities/hardware/hdr/MultiBrightenAreaStateMachine$PhotoState$processMessage$1\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,804:1\n120#2,10:805\n*S KotlinDebug\n*F\n+ 1 MultiBrightenAreaStateMachine.kt\ncom/oplus/gallery/framework/abilities/hardware/hdr/MultiBrightenAreaStateMachine$PhotoState$processMessage$1\n*L\n544#1:805,10\n*E\n"})
        /* loaded from: classes9.dex */
        public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            Object L$0;
            Object L$1;
            Object L$2;
            int label;
            final /* synthetic */ d this$0;
            final /* synthetic */ MultiBrightenAreaStateMachine this$1;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(d dVar, MultiBrightenAreaStateMachine multiBrightenAreaStateMachine, Continuation<? super b> continuation) {
                super(2, continuation);
                this.this$0 = dVar;
                this.this$1 = multiBrightenAreaStateMachine;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.this$0, this.this$1, continuation);
            }

            /* JADX DEBUG: Failed to insert an additional move for type inference into block B:34:0x000a */
            /* JADX DEBUG: Failed to insert an additional move for type inference into block B:14:0x003a */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r4v0 */
            /* JADX WARN: Type inference failed for: r4v1, types: [kotlinx.coroutines.sync.Mutex] */
            /* JADX WARN: Type inference failed for: r4v2 */
            /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.Object] */
            /* JADX WARN: Type inference failed for: r4v13 */
            /* JADX WARN: Type inference failed for: r4v14 */
            /* JADX WARNING: Removed duplicated region for block: B:26:0x008e A[RETURN] */
            /* JADX WARNING: Removed duplicated region for block: B:27:0x008f  */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                /*
                    r7 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r7.label
                    r2 = 3
                    r3 = 2
                    r4 = 1
                    r5 = 0
                    if (r1 == 0) goto L_0x004f
                    if (r1 == r4) goto L_0x003d
                    if (r1 == r3) goto L_0x002a
                    if (r1 != r2) goto L_0x0022
                    java.lang.Object r0 = r7.L$1
                    com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine r0 = (com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine) r0
                    java.lang.Object r7 = r7.L$0
                    kotlinx.coroutines.sync.Mutex r7 = (kotlinx.coroutines.sync.Mutex) r7
                    kotlin.ResultKt.throwOnFailure(r8)     // Catch: all -> 0x001f
                    goto L_0x0091
                L_0x001f:
                    r8 = move-exception
                    goto L_0x00a3
                L_0x0022:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r8)
                    throw r7
                L_0x002a:
                    java.lang.Object r1 = r7.L$2
                    com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine r1 = (com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine) r1
                    java.lang.Object r3 = r7.L$1
                    com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine$d r3 = (com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine.d) r3
                    java.lang.Object r4 = r7.L$0
                    kotlinx.coroutines.sync.Mutex r4 = (kotlinx.coroutines.sync.Mutex) r4
                    kotlin.ResultKt.throwOnFailure(r8)     // Catch: all -> 0x003a
                    goto L_0x007e
                L_0x003a:
                    r7 = move-exception
                    goto L_0x00a5
                L_0x003d:
                    java.lang.Object r1 = r7.L$2
                    com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine r1 = (com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine) r1
                    java.lang.Object r4 = r7.L$1
                    com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine$d r4 = (com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine.d) r4
                    java.lang.Object r6 = r7.L$0
                    kotlinx.coroutines.sync.Mutex r6 = (kotlinx.coroutines.sync.Mutex) r6
                    kotlin.ResultKt.throwOnFailure(r8)
                    r8 = r4
                    r4 = r6
                    goto L_0x006e
                L_0x004f:
                    kotlin.ResultKt.throwOnFailure(r8)
                    java.lang.String r8 = "MultiBrightenAreaStateMachine.PHOTO_START_PRESENT.PRE_ACTIVE"
                    com.oplus.aiunit.vision.qi8.d(r8)
                    com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine$d r8 = r7.this$0
                    kotlinx.coroutines.sync.Mutex r1 = r8.f
                    com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine r6 = r7.this$1
                    r7.L$0 = r1
                    r7.L$1 = r8
                    r7.L$2 = r6
                    r7.label = r4
                    java.lang.Object r4 = r1.lock(r5, r7)
                    if (r4 != r0) goto L_0x006c
                    return r0
                L_0x006c:
                    r4 = r1
                    r1 = r6
                L_0x006e:
                    r7.L$0 = r4     // Catch: all -> 0x003a
                    r7.L$1 = r8     // Catch: all -> 0x003a
                    r7.L$2 = r1     // Catch: all -> 0x003a
                    r7.label = r3     // Catch: all -> 0x003a
                    java.lang.Object r3 = com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine.d.f(r8, r7)     // Catch: all -> 0x003a
                    if (r3 != r0) goto L_0x007d
                    return r0
                L_0x007d:
                    r3 = r8
                L_0x007e:
                    com.oplus.gallery.framework.abilities.hardware.IScreen$BrightenScene r8 = com.oplus.gallery.framework.abilities.hardware.IScreen.BrightenScene.PHOTO_PAGE_HDR     // Catch: all -> 0x003a
                    r7.L$0 = r4     // Catch: all -> 0x003a
                    r7.L$1 = r1     // Catch: all -> 0x003a
                    r7.L$2 = r5     // Catch: all -> 0x003a
                    r7.label = r2     // Catch: all -> 0x003a
                    java.lang.Object r7 = com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine.d.e(r3, r8, r7)     // Catch: all -> 0x003a
                    if (r7 != r0) goto L_0x008f
                    return r0
                L_0x008f:
                    r0 = r1
                    r7 = r4
                L_0x0091:
                    com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession$ChannelState r8 = com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession.ChannelState.ACTIVE     // Catch: all -> 0x001f
                    com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine$d r1 = r0.o     // Catch: all -> 0x001f
                    com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine.j(r0, r8, r1)     // Catch: all -> 0x001f
                    kotlin.Unit r8 = kotlin.Unit.INSTANCE     // Catch: all -> 0x001f
                    r7.unlock(r5)
                    com.oplus.aiunit.vision.qi8.g()
                    kotlin.Unit r7 = kotlin.Unit.INSTANCE
                    return r7
                L_0x00a3:
                    r4 = r7
                    r7 = r8
                L_0x00a5:
                    r4.unlock(r5)
                    throw r7
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine.d.b.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* compiled from: MultiBrightenAreaStateMachine.kt */
        @DebugMetadata(c = "com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine$PhotoState$processMessage$2", f = "MultiBrightenAreaStateMachine.kt", i = {0, 1, 2}, l = {810, 556, 557}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$0", "L$0"})
        @SourceDebugExtension({"SMAP\nMultiBrightenAreaStateMachine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiBrightenAreaStateMachine.kt\ncom/oplus/gallery/framework/abilities/hardware/hdr/MultiBrightenAreaStateMachine$PhotoState$processMessage$2\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,804:1\n120#2,10:805\n*S KotlinDebug\n*F\n+ 1 MultiBrightenAreaStateMachine.kt\ncom/oplus/gallery/framework/abilities/hardware/hdr/MultiBrightenAreaStateMachine$PhotoState$processMessage$2\n*L\n555#1:805,10\n*E\n"})
        /* loaded from: classes9.dex */
        public static final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            Object L$0;
            Object L$1;
            Object L$2;
            int label;
            final /* synthetic */ d this$0;
            final /* synthetic */ MultiBrightenAreaStateMachine this$1;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public c(d dVar, MultiBrightenAreaStateMachine multiBrightenAreaStateMachine, Continuation<? super c> continuation) {
                super(2, continuation);
                this.this$0 = dVar;
                this.this$1 = multiBrightenAreaStateMachine;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new c(this.this$0, this.this$1, continuation);
            }

            /* JADX DEBUG: Failed to insert an additional move for type inference into block B:34:0x000a */
            /* JADX DEBUG: Failed to insert an additional move for type inference into block B:14:0x003a */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r4v0 */
            /* JADX WARN: Type inference failed for: r4v1, types: [kotlinx.coroutines.sync.Mutex] */
            /* JADX WARN: Type inference failed for: r4v2 */
            /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.Object] */
            /* JADX WARN: Type inference failed for: r4v13 */
            /* JADX WARN: Type inference failed for: r4v14 */
            /* JADX WARNING: Removed duplicated region for block: B:26:0x008e A[RETURN] */
            /* JADX WARNING: Removed duplicated region for block: B:27:0x008f  */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                /*
                    r7 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r7.label
                    r2 = 3
                    r3 = 2
                    r4 = 1
                    r5 = 0
                    if (r1 == 0) goto L_0x004f
                    if (r1 == r4) goto L_0x003d
                    if (r1 == r3) goto L_0x002a
                    if (r1 != r2) goto L_0x0022
                    java.lang.Object r0 = r7.L$1
                    com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine r0 = (com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine) r0
                    java.lang.Object r7 = r7.L$0
                    kotlinx.coroutines.sync.Mutex r7 = (kotlinx.coroutines.sync.Mutex) r7
                    kotlin.ResultKt.throwOnFailure(r8)     // Catch: all -> 0x001f
                    goto L_0x0091
                L_0x001f:
                    r8 = move-exception
                    goto L_0x00a3
                L_0x0022:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r8)
                    throw r7
                L_0x002a:
                    java.lang.Object r1 = r7.L$2
                    com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine r1 = (com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine) r1
                    java.lang.Object r3 = r7.L$1
                    com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine$d r3 = (com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine.d) r3
                    java.lang.Object r4 = r7.L$0
                    kotlinx.coroutines.sync.Mutex r4 = (kotlinx.coroutines.sync.Mutex) r4
                    kotlin.ResultKt.throwOnFailure(r8)     // Catch: all -> 0x003a
                    goto L_0x007e
                L_0x003a:
                    r7 = move-exception
                    goto L_0x00a5
                L_0x003d:
                    java.lang.Object r1 = r7.L$2
                    com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine r1 = (com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine) r1
                    java.lang.Object r4 = r7.L$1
                    com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine$d r4 = (com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine.d) r4
                    java.lang.Object r6 = r7.L$0
                    kotlinx.coroutines.sync.Mutex r6 = (kotlinx.coroutines.sync.Mutex) r6
                    kotlin.ResultKt.throwOnFailure(r8)
                    r8 = r4
                    r4 = r6
                    goto L_0x006e
                L_0x004f:
                    kotlin.ResultKt.throwOnFailure(r8)
                    java.lang.String r8 = "MultiBrightenAreaStateMachine.PHOTO_START_PRESENT.THUMBNAIL"
                    com.oplus.aiunit.vision.qi8.d(r8)
                    com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine$d r8 = r7.this$0
                    kotlinx.coroutines.sync.Mutex r1 = r8.f
                    com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine r6 = r7.this$1
                    r7.L$0 = r1
                    r7.L$1 = r8
                    r7.L$2 = r6
                    r7.label = r4
                    java.lang.Object r4 = r1.lock(r5, r7)
                    if (r4 != r0) goto L_0x006c
                    return r0
                L_0x006c:
                    r4 = r1
                    r1 = r6
                L_0x006e:
                    r7.L$0 = r4     // Catch: all -> 0x003a
                    r7.L$1 = r8     // Catch: all -> 0x003a
                    r7.L$2 = r1     // Catch: all -> 0x003a
                    r7.label = r3     // Catch: all -> 0x003a
                    java.lang.Object r3 = com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine.d.f(r8, r7)     // Catch: all -> 0x003a
                    if (r3 != r0) goto L_0x007d
                    return r0
                L_0x007d:
                    r3 = r8
                L_0x007e:
                    com.oplus.gallery.framework.abilities.hardware.IScreen$BrightenScene r8 = com.oplus.gallery.framework.abilities.hardware.IScreen.BrightenScene.PHOTO_PAGE_HDR     // Catch: all -> 0x003a
                    r7.L$0 = r4     // Catch: all -> 0x003a
                    r7.L$1 = r1     // Catch: all -> 0x003a
                    r7.L$2 = r5     // Catch: all -> 0x003a
                    r7.label = r2     // Catch: all -> 0x003a
                    java.lang.Object r7 = com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine.d.e(r3, r8, r7)     // Catch: all -> 0x003a
                    if (r7 != r0) goto L_0x008f
                    return r0
                L_0x008f:
                    r0 = r1
                    r7 = r4
                L_0x0091:
                    com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession$ChannelState r8 = com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession.ChannelState.ACTIVE     // Catch: all -> 0x001f
                    com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine$d r1 = r0.o     // Catch: all -> 0x001f
                    com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine.j(r0, r8, r1)     // Catch: all -> 0x001f
                    kotlin.Unit r8 = kotlin.Unit.INSTANCE     // Catch: all -> 0x001f
                    r7.unlock(r5)
                    com.oplus.aiunit.vision.qi8.g()
                    kotlin.Unit r7 = kotlin.Unit.INSTANCE
                    return r7
                L_0x00a3:
                    r4 = r7
                    r7 = r8
                L_0x00a5:
                    r4.unlock(r5)
                    throw r7
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine.d.c.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* compiled from: MultiBrightenAreaStateMachine.kt */
        @DebugMetadata(c = "com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine$PhotoState$processMessage$3", f = "MultiBrightenAreaStateMachine.kt", i = {0, 1, 2}, l = {810, 567, 568}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$0", "L$0"})
        @SourceDebugExtension({"SMAP\nMultiBrightenAreaStateMachine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiBrightenAreaStateMachine.kt\ncom/oplus/gallery/framework/abilities/hardware/hdr/MultiBrightenAreaStateMachine$PhotoState$processMessage$3\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,804:1\n120#2,10:805\n*S KotlinDebug\n*F\n+ 1 MultiBrightenAreaStateMachine.kt\ncom/oplus/gallery/framework/abilities/hardware/hdr/MultiBrightenAreaStateMachine$PhotoState$processMessage$3\n*L\n566#1:805,10\n*E\n"})
        /* renamed from: com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine$d$d  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0794d extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            Object L$0;
            Object L$1;
            Object L$2;
            int label;
            final /* synthetic */ d this$0;
            final /* synthetic */ MultiBrightenAreaStateMachine this$1;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0794d(d dVar, MultiBrightenAreaStateMachine multiBrightenAreaStateMachine, Continuation<? super C0794d> continuation) {
                super(2, continuation);
                this.this$0 = dVar;
                this.this$1 = multiBrightenAreaStateMachine;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0794d(this.this$0, this.this$1, continuation);
            }

            /* JADX DEBUG: Failed to insert an additional move for type inference into block B:34:0x000a */
            /* JADX DEBUG: Failed to insert an additional move for type inference into block B:14:0x003a */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r4v0 */
            /* JADX WARN: Type inference failed for: r4v1, types: [kotlinx.coroutines.sync.Mutex] */
            /* JADX WARN: Type inference failed for: r4v2 */
            /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.Object] */
            /* JADX WARN: Type inference failed for: r4v13 */
            /* JADX WARN: Type inference failed for: r4v14 */
            /* JADX WARNING: Removed duplicated region for block: B:26:0x008e A[RETURN] */
            /* JADX WARNING: Removed duplicated region for block: B:27:0x008f  */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                /*
                    r7 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r7.label
                    r2 = 3
                    r3 = 2
                    r4 = 1
                    r5 = 0
                    if (r1 == 0) goto L_0x004f
                    if (r1 == r4) goto L_0x003d
                    if (r1 == r3) goto L_0x002a
                    if (r1 != r2) goto L_0x0022
                    java.lang.Object r0 = r7.L$1
                    com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine r0 = (com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine) r0
                    java.lang.Object r7 = r7.L$0
                    kotlinx.coroutines.sync.Mutex r7 = (kotlinx.coroutines.sync.Mutex) r7
                    kotlin.ResultKt.throwOnFailure(r8)     // Catch: all -> 0x001f
                    goto L_0x0091
                L_0x001f:
                    r8 = move-exception
                    goto L_0x00a3
                L_0x0022:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r8)
                    throw r7
                L_0x002a:
                    java.lang.Object r1 = r7.L$2
                    com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine r1 = (com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine) r1
                    java.lang.Object r3 = r7.L$1
                    com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine$d r3 = (com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine.d) r3
                    java.lang.Object r4 = r7.L$0
                    kotlinx.coroutines.sync.Mutex r4 = (kotlinx.coroutines.sync.Mutex) r4
                    kotlin.ResultKt.throwOnFailure(r8)     // Catch: all -> 0x003a
                    goto L_0x007e
                L_0x003a:
                    r7 = move-exception
                    goto L_0x00a5
                L_0x003d:
                    java.lang.Object r1 = r7.L$2
                    com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine r1 = (com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine) r1
                    java.lang.Object r4 = r7.L$1
                    com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine$d r4 = (com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine.d) r4
                    java.lang.Object r6 = r7.L$0
                    kotlinx.coroutines.sync.Mutex r6 = (kotlinx.coroutines.sync.Mutex) r6
                    kotlin.ResultKt.throwOnFailure(r8)
                    r8 = r4
                    r4 = r6
                    goto L_0x006e
                L_0x004f:
                    kotlin.ResultKt.throwOnFailure(r8)
                    java.lang.String r8 = "MultiBrightenAreaStateMachine.PHOTO_START_PRESENT.INVALIDATING"
                    com.oplus.aiunit.vision.qi8.d(r8)
                    com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine$d r8 = r7.this$0
                    kotlinx.coroutines.sync.Mutex r1 = r8.f
                    com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine r6 = r7.this$1
                    r7.L$0 = r1
                    r7.L$1 = r8
                    r7.L$2 = r6
                    r7.label = r4
                    java.lang.Object r4 = r1.lock(r5, r7)
                    if (r4 != r0) goto L_0x006c
                    return r0
                L_0x006c:
                    r4 = r1
                    r1 = r6
                L_0x006e:
                    r7.L$0 = r4     // Catch: all -> 0x003a
                    r7.L$1 = r8     // Catch: all -> 0x003a
                    r7.L$2 = r1     // Catch: all -> 0x003a
                    r7.label = r3     // Catch: all -> 0x003a
                    java.lang.Object r3 = com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine.d.f(r8, r7)     // Catch: all -> 0x003a
                    if (r3 != r0) goto L_0x007d
                    return r0
                L_0x007d:
                    r3 = r8
                L_0x007e:
                    com.oplus.gallery.framework.abilities.hardware.IScreen$BrightenScene r8 = com.oplus.gallery.framework.abilities.hardware.IScreen.BrightenScene.PHOTO_PAGE_HDR     // Catch: all -> 0x003a
                    r7.L$0 = r4     // Catch: all -> 0x003a
                    r7.L$1 = r1     // Catch: all -> 0x003a
                    r7.L$2 = r5     // Catch: all -> 0x003a
                    r7.label = r2     // Catch: all -> 0x003a
                    java.lang.Object r7 = com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine.d.e(r3, r8, r7)     // Catch: all -> 0x003a
                    if (r7 != r0) goto L_0x008f
                    return r0
                L_0x008f:
                    r0 = r1
                    r7 = r4
                L_0x0091:
                    com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession$ChannelState r8 = com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession.ChannelState.ACTIVE     // Catch: all -> 0x001f
                    com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine$d r1 = r0.o     // Catch: all -> 0x001f
                    com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine.j(r0, r8, r1)     // Catch: all -> 0x001f
                    kotlin.Unit r8 = kotlin.Unit.INSTANCE     // Catch: all -> 0x001f
                    r7.unlock(r5)
                    com.oplus.aiunit.vision.qi8.g()
                    kotlin.Unit r7 = kotlin.Unit.INSTANCE
                    return r7
                L_0x00a3:
                    r4 = r7
                    r7 = r8
                L_0x00a5:
                    r4.unlock(r5)
                    throw r7
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine.d.C0794d.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C0794d) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* compiled from: MultiBrightenAreaStateMachine.kt */
        @DebugMetadata(c = "com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine$PhotoState$processMessage$4", f = "MultiBrightenAreaStateMachine.kt", i = {0, 1}, l = {810, 578}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$0"})
        @SourceDebugExtension({"SMAP\nMultiBrightenAreaStateMachine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiBrightenAreaStateMachine.kt\ncom/oplus/gallery/framework/abilities/hardware/hdr/MultiBrightenAreaStateMachine$PhotoState$processMessage$4\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,804:1\n120#2,10:805\n*S KotlinDebug\n*F\n+ 1 MultiBrightenAreaStateMachine.kt\ncom/oplus/gallery/framework/abilities/hardware/hdr/MultiBrightenAreaStateMachine$PhotoState$processMessage$4\n*L\n577#1:805,10\n*E\n"})
        /* loaded from: classes9.dex */
        public static final class e extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            Object L$0;
            Object L$1;
            Object L$2;
            int label;
            final /* synthetic */ d this$0;
            final /* synthetic */ MultiBrightenAreaStateMachine this$1;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public e(d dVar, MultiBrightenAreaStateMachine multiBrightenAreaStateMachine, Continuation<? super e> continuation) {
                super(2, continuation);
                this.this$0 = dVar;
                this.this$1 = multiBrightenAreaStateMachine;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new e(this.this$0, this.this$1, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                MultiBrightenAreaStateMachine multiBrightenAreaStateMachine;
                d dVar;
                Mutex mutex;
                Throwable th;
                Mutex mutex2;
                MultiBrightenAreaStateMachine multiBrightenAreaStateMachine2;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                try {
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        qi8.d("MultiBrightenAreaStateMachine.PHOTO_START_PRESENT.RECYCLING");
                        d dVar2 = this.this$0;
                        mutex = dVar2.f;
                        multiBrightenAreaStateMachine = this.this$1;
                        this.L$0 = mutex;
                        this.L$1 = dVar2;
                        this.L$2 = multiBrightenAreaStateMachine;
                        this.label = 1;
                        if (mutex.lock(null, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        dVar = dVar2;
                    } else if (i == 1) {
                        dVar = (d) this.L$1;
                        Mutex mutex3 = (Mutex) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        multiBrightenAreaStateMachine = (MultiBrightenAreaStateMachine) this.L$2;
                        mutex = mutex3;
                    } else if (i == 2) {
                        multiBrightenAreaStateMachine2 = (MultiBrightenAreaStateMachine) this.L$1;
                        mutex2 = (Mutex) this.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            MultiBrightenAreaStateMachine.j(multiBrightenAreaStateMachine2, IBrightenSession.ChannelState.ACTIVE, multiBrightenAreaStateMachine2.o);
                            Unit unit = Unit.INSTANCE;
                            mutex2.unlock(null);
                            qi8.g();
                            return Unit.INSTANCE;
                        } catch (Throwable th2) {
                            th = th2;
                            mutex = mutex2;
                            mutex.unlock(null);
                            throw th;
                        }
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    IScreen.BrightenScene brightenScene = IScreen.BrightenScene.PHOTO_PAGE_HDR;
                    this.L$0 = mutex;
                    this.L$1 = multiBrightenAreaStateMachine;
                    this.L$2 = null;
                    this.label = 2;
                    if (d.e(dVar, brightenScene, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    mutex2 = mutex;
                    multiBrightenAreaStateMachine2 = multiBrightenAreaStateMachine;
                    MultiBrightenAreaStateMachine.j(multiBrightenAreaStateMachine2, IBrightenSession.ChannelState.ACTIVE, multiBrightenAreaStateMachine2.o);
                    Unit unit = Unit.INSTANCE;
                    mutex2.unlock(null);
                    qi8.g();
                    return Unit.INSTANCE;
                } catch (Throwable th3) {
                    th = th3;
                    mutex.unlock(null);
                    throw th;
                }
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((e) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* compiled from: MultiBrightenAreaStateMachine.kt */
        @DebugMetadata(c = "com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine$PhotoState", f = "MultiBrightenAreaStateMachine.kt", i = {0}, l = {Downloads.Impl.STATUS_CANNOT_RESUME}, m = "recycleInheritedSessionIndex", n = {"this"}, s = {"L$0"})
        /* loaded from: classes9.dex */
        public static final class f extends ContinuationImpl {
            Object L$0;
            int label;
            /* synthetic */ Object result;
            final /* synthetic */ d this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public f(d dVar, Continuation<? super f> continuation) {
                super(continuation);
                this.this$0 = dVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return this.this$0.g(this);
            }
        }

        public d() {
            throw null;
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(MultiBrightenAreaStateMachine multiBrightenAreaStateMachine) {
            super(multiBrightenAreaStateMachine, "PhotoState");
            Intrinsics.checkNotNullParameter("PhotoState", "stateName");
            this.g = multiBrightenAreaStateMachine;
            this.f = MutexKt.Mutex$default(false, 1, null);
        }

        /* JADX WARNING: Removed duplicated region for block: B:10:0x0028  */
        /* JADX WARNING: Removed duplicated region for block: B:14:0x004a  */
        /* JADX WARNING: Removed duplicated region for block: B:17:0x0069  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public static final java.lang.Object e(com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine.d r7, com.oplus.gallery.framework.abilities.hardware.IScreen.BrightenScene r8, kotlin.coroutines.Continuation r9) {
            /*
                r7.getClass()
                boolean r0 = r9 instanceof com.oplus.gallery.framework.abilities.hardware.hdr.i
                if (r0 == 0) goto L_0x0016
                r0 = r9
                com.oplus.gallery.framework.abilities.hardware.hdr.i r0 = (com.oplus.gallery.framework.abilities.hardware.hdr.i) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L_0x0016
                int r1 = r1 - r2
                r0.label = r1
                goto L_0x001b
            L_0x0016:
                com.oplus.gallery.framework.abilities.hardware.hdr.i r0 = new com.oplus.gallery.framework.abilities.hardware.hdr.i
                r0.<init>(r7, r9)
            L_0x001b:
                java.lang.Object r9 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 1
                java.lang.String r4 = "MultiBrightenAreaStateMachine"
                if (r2 == 0) goto L_0x004a
                if (r2 != r3) goto L_0x0042
                java.lang.Object r7 = r0.L$4
                com.oplus.aiunit.vision.xe2 r7 = (com.oplus.aiunit.vision.xe2) r7
                java.lang.Object r8 = r0.L$3
                com.oplus.aiunit.vision.xe2 r8 = (com.oplus.aiunit.vision.xe2) r8
                java.lang.Object r2 = r0.L$2
                java.util.Iterator r2 = (java.util.Iterator) r2
                java.lang.Object r5 = r0.L$1
                com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine r5 = (com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine) r5
                java.lang.Object r6 = r0.L$0
                com.oplus.gallery.framework.abilities.hardware.IScreen$BrightenScene r6 = (com.oplus.gallery.framework.abilities.hardware.IScreen.BrightenScene) r6
                kotlin.ResultKt.throwOnFailure(r9)
                goto L_0x008d
            L_0x0042:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L_0x004a:
                kotlin.ResultKt.throwOnFailure(r9)
                com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine r7 = r7.g
                kotlin.jvm.functions.Function2<com.oplus.gallery.framework.abilities.hardware.IScreen$BrightenScene, java.lang.Integer, java.util.List<com.oplus.aiunit.vision.xe2>> r9 = r7.g
                int r2 = r7.f
                java.lang.Integer r2 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r2)
                java.lang.Object r9 = r9.invoke(r8, r2)
                java.lang.Iterable r9 = (java.lang.Iterable) r9
                java.util.Iterator r9 = r9.iterator()
                r5 = r7
                r2 = r9
            L_0x0063:
                boolean r7 = r2.hasNext()
                if (r7 == 0) goto L_0x00ac
                java.lang.Object r7 = r2.next()
                com.oplus.aiunit.vision.xe2 r7 = (com.oplus.aiunit.vision.xe2) r7
                int r9 = r7.e
                r6 = -1
                if (r9 != r6) goto L_0x0063
                com.oplus.aiunit.vision.ze2 r9 = r5.h
                r0.L$0 = r8
                r0.L$1 = r5
                r0.L$2 = r2
                r0.L$3 = r7
                r0.L$4 = r7
                r0.label = r3
                int r6 = r5.f
                java.lang.Object r9 = r9.c(r6, r3, r0)
                if (r9 != r1) goto L_0x008b
                goto L_0x00b7
            L_0x008b:
                r6 = r8
                r8 = r7
            L_0x008d:
                java.lang.Number r9 = (java.lang.Number) r9
                int r9 = r9.intValue()
                r7.e = r9
                java.lang.StringBuilder r7 = new java.lang.StringBuilder
                java.lang.String r9 = "Assign session "
                r7.<init>(r9)
                r7.append(r8)
                java.lang.String r9 = " with index "
                r7.append(r9)
                int r8 = r8.e
                r9 = 0
                com.oplus.aiunit.vision.d3c.a(r7, r8, r4, r9)
                r8 = r6
                goto L_0x0063
            L_0x00ac:
                com.oplus.gallery.framework.abilities.hardware.hdr.j r7 = new com.oplus.gallery.framework.abilities.hardware.hdr.j
                r7.<init>(r8)
                r8 = 2
                com.oplus.aiunit.vision.kg8.i(r4, r7, r8)
                kotlin.Unit r1 = kotlin.Unit.INSTANCE
            L_0x00b7:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine.d.e(com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine$d, com.oplus.gallery.framework.abilities.hardware.IScreen$BrightenScene, kotlin.coroutines.Continuation):java.lang.Object");
        }

        public static final Object f(d dVar, Continuation continuation) {
            xe2 xe2;
            xe2 xe22 = dVar.d;
            if (!(xe22 == null || (xe2 = dVar.e) == null)) {
                if (xe2.k() || xe2.e != -1) {
                    xe22.c(xe2);
                    kg8.e("MultiBrightenAreaStateMachine", "Inherited Session " + dVar.d + " from " + xe2, null);
                } else {
                    kg8.u("MultiBrightenAreaStateMachine", null, new k(xe2), 2);
                }
                dVar.e = null;
            }
            Object g = dVar.g(continuation);
            if (g == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return g;
            }
            return Unit.INSTANCE;
        }

        @Override // com.oplus.gallery.framework.abilities.hardware.hdr.b.a, com.oplus.aiunit.vision.k7l
        public final void a() {
            super.a();
            MultiBrightenAreaStateMachine multiBrightenAreaStateMachine = this.g;
            if (multiBrightenAreaStateMachine.j == IBrightenSession.ChannelState.INITIAL) {
                IBrightenSession.ChannelState channelState = IBrightenSession.ChannelState.ACTIVE;
                multiBrightenAreaStateMachine.j = channelState;
                multiBrightenAreaStateMachine.i.g(multiBrightenAreaStateMachine.f, channelState);
            }
        }

        @Override // com.oplus.gallery.framework.abilities.hardware.hdr.b.a, com.oplus.aiunit.vision.k7l
        public final boolean c(Message message) {
            xe2 xe2;
            xe2 xe22;
            Intrinsics.checkNotNullParameter(message, NotificationCompat.CATEGORY_MESSAGE);
            MultiBrightenAreaStateMachine multiBrightenAreaStateMachine = this.g;
            multiBrightenAreaStateMachine.h(message, this);
            int i = message.what;
            xe2 xe23 = null;
            if (i == BrightenMessage.PREVIEW_EXIT_SESSION_OPEN.getWhat()) {
                multiBrightenAreaStateMachine.g(multiBrightenAreaStateMachine.m);
                this.d = null;
            } else if (i == BrightenMessage.PHOTO_START_PRESENT.getWhat()) {
                Object obj = message.obj;
                if (obj instanceof xe2) {
                    xe22 = (xe2) obj;
                } else {
                    xe22 = null;
                }
                this.d = xe22;
                int i2 = a.f14152a[multiBrightenAreaStateMachine.j.ordinal()];
                y41 y41 = y41.f12395a;
                if (i2 == 1) {
                    Job unused = BuildersKt__Builders_commonKt.launch$default(y41, tfj.b(Dispatchers.INSTANCE), null, new b(this, multiBrightenAreaStateMachine, null), 2, null);
                } else if (i2 == 2) {
                    Job unused2 = BuildersKt__Builders_commonKt.launch$default(y41, tfj.b(Dispatchers.INSTANCE), null, new c(this, multiBrightenAreaStateMachine, null), 2, null);
                } else if (i2 == 3) {
                    Job unused3 = BuildersKt__Builders_commonKt.launch$default(y41, tfj.b(Dispatchers.INSTANCE), null, new C0794d(this, multiBrightenAreaStateMachine, null), 2, null);
                } else if (i2 == 4) {
                    Job unused4 = BuildersKt__Builders_commonKt.launch$default(y41, tfj.b(Dispatchers.INSTANCE), null, new e(this, multiBrightenAreaStateMachine, null), 2, null);
                }
            } else if (i != BrightenMessage.PHOTO_STOP_PRESENT.getWhat()) {
                int what = BrightenMessage.PHOTO_START_INVALIDATE.getWhat();
                int i3 = multiBrightenAreaStateMachine.f;
                if (i == what) {
                    xe2 xe24 = this.d;
                    if (xe24 != null) {
                        xe2 = xe24.a();
                        SurfaceControl surfaceControl = xe24.c;
                        xe2.c = surfaceControl;
                        if (surfaceControl != null) {
                            xe2.h = xzb.e(surfaceControl);
                        }
                        xe2.l = xe24.l;
                    } else {
                        xe2 = null;
                    }
                    b bVar = multiBrightenAreaStateMachine.p;
                    bVar.d = xe2;
                    if (bVar.d == null) {
                        IScreen.BrightenScene brightenScene = IScreen.BrightenScene.PHOTO_PAGE_HDR;
                        ux6 ux6 = new ux6(0);
                        ux6.b();
                        for (xe2 xe25 : multiBrightenAreaStateMachine.g.invoke(brightenScene, Integer.valueOf(i3))) {
                            IBrightenSession.a.a(xe25, ux6, null, 6);
                            kg8.A("MultiBrightenAreaStateMachine", "markSessionsInvisible, force session " + xe25 + " invisible");
                        }
                    }
                    multiBrightenAreaStateMachine.g(bVar);
                } else if (i == BrightenMessage.PHOTO_START_RECYCLE.getWhat()) {
                    xe2 xe26 = this.d;
                    c cVar = multiBrightenAreaStateMachine.q;
                    cVar.d = xe26;
                    multiBrightenAreaStateMachine.g(cVar);
                } else if (i == BrightenMessage.ENTER_EDIT_PAGE.getWhat()) {
                    multiBrightenAreaStateMachine.g(multiBrightenAreaStateMachine.n);
                    IBrightenSession.ChannelState channelState = IBrightenSession.ChannelState.THUMBNAIL;
                    multiBrightenAreaStateMachine.j = channelState;
                    multiBrightenAreaStateMachine.i.g(i3, channelState);
                    xe2 xe27 = this.d;
                    if (xe27 != null) {
                        xe23 = xe27.a();
                    }
                    xe2 xe28 = this.d;
                    if (xe28 != null) {
                        xe28.reset();
                    }
                    Message obtain = Message.obtain(multiBrightenAreaStateMachine.b, BrightenMessage.PHOTO_SHOW_THUMBNAIL.getWhat(), xe23);
                    o7l.c cVar2 = multiBrightenAreaStateMachine.b;
                    if (cVar2 != null) {
                        cVar2.sendMessage(obtain);
                    }
                } else {
                    super.c(message);
                    return false;
                }
            } else if (Intrinsics.areEqual(this.d, message.obj)) {
                this.d = null;
                kg8.A("MultiBrightenAreaStateMachine", "Session stop presented, need set presentedSession instance null.");
            }
            return true;
        }

        /* JADX WARNING: Removed duplicated region for block: B:10:0x0023  */
        /* JADX WARNING: Removed duplicated region for block: B:14:0x0035  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object g(kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
            /*
                r6 = this;
                boolean r0 = r7 instanceof com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine.d.f
                if (r0 == 0) goto L_0x0013
                r0 = r7
                com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine$d$f r0 = (com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine.d.f) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L_0x0013
                int r1 = r1 - r2
                r0.label = r1
                goto L_0x0018
            L_0x0013:
                com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine$d$f r0 = new com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine$d$f
                r0.<init>(r6, r7)
            L_0x0018:
                java.lang.Object r7 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L_0x0035
                if (r2 != r3) goto L_0x002d
                java.lang.Object r6 = r0.L$0
                com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine$d r6 = (com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine.d) r6
                kotlin.ResultKt.throwOnFailure(r7)
                goto L_0x0067
            L_0x002d:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L_0x0035:
                kotlin.ResultKt.throwOnFailure(r7)
                com.oplus.aiunit.vision.xe2 r7 = r6.e
                if (r7 == 0) goto L_0x008c
                java.lang.Object r2 = r7.f
                monitor-enter(r2)
                int r4 = r7.e     // Catch: all -> 0x0089
                r5 = -1
                if (r4 != r5) goto L_0x0047
                monitor-exit(r2)
                r2 = 0
                goto L_0x004c
            L_0x0047:
                boolean r4 = r7.g     // Catch: all -> 0x0089
                r4 = r4 ^ r3
                monitor-exit(r2)
                r2 = r4
            L_0x004c:
                if (r2 == 0) goto L_0x008c
                java.lang.Object r2 = r7.f
                monitor-enter(r2)
                int r4 = r7.e     // Catch: all -> 0x0086
                r7.e = r5     // Catch: all -> 0x0086
                monitor-exit(r2)
                com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine r7 = r6.g
                com.oplus.aiunit.vision.ze2 r2 = r7.h
                r0.L$0 = r6
                r0.label = r3
                int r7 = r7.f
                java.lang.Object r7 = r2.d(r7, r4, r0)
                if (r7 != r1) goto L_0x0067
                return r1
            L_0x0067:
                r7 = 0
                r6.e = r7
                java.lang.StringBuilder r7 = new java.lang.StringBuilder
                java.lang.String r0 = "recycleInheritedSessionIndex PhotoState recycle "
                r7.<init>(r0)
                com.oplus.aiunit.vision.xe2 r6 = r6.e
                r7.append(r6)
                java.lang.String r6 = " index"
                r7.append(r6)
                java.lang.String r6 = r7.toString()
                java.lang.String r7 = "MultiBrightenAreaStateMachine"
                com.oplus.aiunit.vision.kg8.A(r7, r6)
                goto L_0x008c
            L_0x0086:
                r6 = move-exception
                monitor-exit(r2)
                throw r6
            L_0x0089:
                r6 = move-exception
                monitor-exit(r2)
                throw r6
            L_0x008c:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine.d.g(kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* compiled from: MultiBrightenAreaStateMachine.kt */
    /* loaded from: classes9.dex */
    public final class e extends b.a {
        public xe2 d;
        public final /* synthetic */ MultiBrightenAreaStateMachine e;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(MultiBrightenAreaStateMachine multiBrightenAreaStateMachine) {
            super(multiBrightenAreaStateMachine, "PreviewEnterState");
            Intrinsics.checkNotNullParameter("PreviewEnterState", "stateName");
            this.e = multiBrightenAreaStateMachine;
        }

        @Override // com.oplus.gallery.framework.abilities.hardware.hdr.b.a, com.oplus.aiunit.vision.k7l
        public final void a() {
            super.a();
            IBrightenSession.ChannelState channelState = IBrightenSession.ChannelState.PRE_ACTIVE;
            MultiBrightenAreaStateMachine multiBrightenAreaStateMachine = this.e;
            multiBrightenAreaStateMachine.j = channelState;
            multiBrightenAreaStateMachine.i.g(multiBrightenAreaStateMachine.f, channelState);
        }

        @Override // com.oplus.gallery.framework.abilities.hardware.hdr.b.a, com.oplus.aiunit.vision.k7l
        public final void b() {
            super.b();
            this.d = null;
        }

        @Override // com.oplus.gallery.framework.abilities.hardware.hdr.b.a, com.oplus.aiunit.vision.k7l
        public final boolean c(Message message) {
            xe2 xe2;
            Intrinsics.checkNotNullParameter(message, NotificationCompat.CATEGORY_MESSAGE);
            MultiBrightenAreaStateMachine multiBrightenAreaStateMachine = this.e;
            multiBrightenAreaStateMachine.h(message, this);
            int i = message.what;
            boolean z = false;
            if (i == BrightenMessage.PREVIEW_ENTER_SESSION_CLOSE.getWhat()) {
                int what = BrightenMessage.PHOTO_START_PRESENT.getWhat();
                o7l.c cVar = multiBrightenAreaStateMachine.b;
                if (cVar != null) {
                    Iterator<Message> it = cVar.q.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (it.next().what == what) {
                                z = true;
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                }
                if (z) {
                    Object obj = message.obj;
                    if (obj instanceof xe2) {
                        xe2 = (xe2) obj;
                    } else {
                        xe2 = null;
                    }
                    d dVar = multiBrightenAreaStateMachine.o;
                    dVar.e = xe2;
                    multiBrightenAreaStateMachine.g(dVar);
                } else {
                    multiBrightenAreaStateMachine.b(Message.obtain(multiBrightenAreaStateMachine.b, BrightenMessage.PHOTO_SHOW_THUMBNAIL.getWhat(), message.obj));
                    multiBrightenAreaStateMachine.g(multiBrightenAreaStateMachine.n);
                }
            } else if (i == BrightenMessage.PHOTO_START_PRESENT.getWhat()) {
                kg8.A("MultiBrightenAreaStateMachine", "Receive PHOTO_START_PRESENT in PreviewEnterState state, defer to next state.");
                multiBrightenAreaStateMachine.b(message);
            } else {
                super.c(message);
                return false;
            }
            return true;
        }
    }

    /* compiled from: MultiBrightenAreaStateMachine.kt */
    /* loaded from: classes9.dex */
    public final class f extends b.a {
        public final /* synthetic */ MultiBrightenAreaStateMachine d;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(MultiBrightenAreaStateMachine multiBrightenAreaStateMachine) {
            super(multiBrightenAreaStateMachine, "PreviewExitState");
            Intrinsics.checkNotNullParameter("PreviewExitState", "stateName");
            this.d = multiBrightenAreaStateMachine;
        }

        @Override // com.oplus.gallery.framework.abilities.hardware.hdr.b.a, com.oplus.aiunit.vision.k7l
        public final void a() {
            super.a();
            IBrightenSession.ChannelState channelState = IBrightenSession.ChannelState.CLOSING;
            MultiBrightenAreaStateMachine multiBrightenAreaStateMachine = this.d;
            multiBrightenAreaStateMachine.j = channelState;
            multiBrightenAreaStateMachine.i.g(multiBrightenAreaStateMachine.f, channelState);
        }

        @Override // com.oplus.gallery.framework.abilities.hardware.hdr.b.a, com.oplus.aiunit.vision.k7l
        public final boolean c(Message message) {
            Intrinsics.checkNotNullParameter(message, NotificationCompat.CATEGORY_MESSAGE);
            MultiBrightenAreaStateMachine multiBrightenAreaStateMachine = this.d;
            multiBrightenAreaStateMachine.h(message, this);
            if (message.what == BrightenMessage.PREVIEW_EXIT_SESSION_CLOSE.getWhat()) {
                multiBrightenAreaStateMachine.i.g(multiBrightenAreaStateMachine.f, IBrightenSession.ChannelState.RESET);
                multiBrightenAreaStateMachine.g(multiBrightenAreaStateMachine.k);
                return true;
            }
            super.c(message);
            return false;
        }
    }

    /* compiled from: MultiBrightenAreaStateMachine.kt */
    /* loaded from: classes9.dex */
    public final class g extends b.a {
        public xe2 d;
        public xe2 e;
        public final /* synthetic */ MultiBrightenAreaStateMachine f;

        /* compiled from: MultiBrightenAreaStateMachine.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ g this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(g gVar) {
                super(0);
                this.this$0 = gVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "Will reset and close pendingSession:" + this.this$0.e;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(MultiBrightenAreaStateMachine multiBrightenAreaStateMachine) {
            super(multiBrightenAreaStateMachine, "ThumbnailState");
            Intrinsics.checkNotNullParameter("ThumbnailState", "stateName");
            this.f = multiBrightenAreaStateMachine;
        }

        @Override // com.oplus.gallery.framework.abilities.hardware.hdr.b.a, com.oplus.aiunit.vision.k7l
        public final void b() {
            super.b();
            this.d = null;
        }

        @Override // com.oplus.gallery.framework.abilities.hardware.hdr.b.a, com.oplus.aiunit.vision.k7l
        public final boolean c(Message message) {
            xe2 xe2;
            xe2 xe22;
            Unit unit;
            Intrinsics.checkNotNullParameter(message, NotificationCompat.CATEGORY_MESSAGE);
            MultiBrightenAreaStateMachine multiBrightenAreaStateMachine = this.f;
            multiBrightenAreaStateMachine.h(message, this);
            int i = message.what;
            if (i == BrightenMessage.PREVIEW_EXIT_SESSION_OPEN.getWhat()) {
                multiBrightenAreaStateMachine.g(multiBrightenAreaStateMachine.m);
            } else {
                int what = BrightenMessage.PHOTO_SHOW_THUMBNAIL.getWhat();
                a6a a6a = multiBrightenAreaStateMachine.i;
                int i2 = multiBrightenAreaStateMachine.f;
                if (i == what) {
                    Object obj = message.obj;
                    if (obj instanceof xe2) {
                        xe22 = (xe2) obj;
                    } else {
                        xe22 = null;
                    }
                    if (xe22 != null) {
                        List<xe2> invoke = multiBrightenAreaStateMachine.g.invoke(IScreen.BrightenScene.PHOTO_PAGE_HDR_THUMBNAIL, Integer.valueOf(i2));
                        if (invoke.isEmpty()) {
                            this.e = xe22;
                            kg8.A("MultiBrightenAreaStateMachine", "[PHOTO_SHOW_THUMBNAIL] in ThumbnailState, no thumbnailSession, pending session" + xe22 + FilenameUtils.EXTENSION_SEPARATOR);
                        } else if (invoke.size() == 1) {
                            xe2 xe23 = (xe2) CollectionsKt.first((List<? extends Object>) invoke);
                            this.d = xe23;
                            xe23.c(xe22);
                            kg8.A("MultiBrightenAreaStateMachine", "Session " + xe23 + " successfully inherited form " + xe22);
                            IBrightenSession.ChannelState channelState = IBrightenSession.ChannelState.THUMBNAIL;
                            multiBrightenAreaStateMachine.j = channelState;
                            a6a.g(i2, channelState);
                        } else {
                            this.e = xe22;
                            kg8.A("MultiBrightenAreaStateMachine", "Error, current list size is " + invoke.size() + " when inherit thumbnail session");
                        }
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    if (unit == null) {
                        kg8.o("MultiBrightenAreaStateMachine", "ThumbnailState inheritedSession is null when receive message PHOTO_SHOW_THUMBNAIL.", null);
                    }
                } else {
                    BrightenMessage brightenMessage = BrightenMessage.PHOTO_START_PRESENT;
                    if (i == brightenMessage.getWhat()) {
                        kg8.A("MultiBrightenAreaStateMachine", "Receive PHOTO_START_PRESENT in PreviewEnterState state, defer to next state.");
                        xe2 xe24 = this.d;
                        if (xe24 == null) {
                            xe24 = this.e;
                        }
                        d dVar = multiBrightenAreaStateMachine.o;
                        dVar.e = xe24;
                        multiBrightenAreaStateMachine.b(message);
                        multiBrightenAreaStateMachine.g(dVar);
                    } else if (i == BrightenMessage.PHOTO_FOCUS_CHANGED.getWhat()) {
                        kg8.A("MultiBrightenAreaStateMachine", "Current photo focus changed, the current thumbnail session should not be inherited.");
                        this.d = null;
                        if (this.e != null) {
                            kg8.i("MultiBrightenAreaStateMachine", new a(this), 2);
                            xe2 xe25 = this.e;
                            if (xe25 != null) {
                                ux6 ux6 = new ux6(0);
                                ux6.b();
                                IBrightenSession.a.a(xe25, ux6, null, 6);
                            }
                            xe2 xe26 = this.e;
                            if (xe26 != null) {
                                xe26.reset();
                            }
                            xe2 xe27 = this.e;
                            if (xe27 != null) {
                                xe27.close();
                            }
                        }
                        this.e = null;
                    } else if (i == BrightenMessage.PHOTO_START_RECYCLE.getWhat()) {
                        xe2 xe28 = this.d;
                        if (xe28 != null) {
                            ux6 ux62 = new ux6(0);
                            ux62.b();
                            IBrightenSession.a.a(xe28, ux62, null, 6);
                            xe28.reset();
                            kg8.A("MultiBrightenAreaStateMachine", multiBrightenAreaStateMachine.c().getName() + " ,set thumbnailSession invisible.");
                        }
                        this.d = null;
                        multiBrightenAreaStateMachine.g(multiBrightenAreaStateMachine.q);
                    } else if (i == BrightenMessage.PHOTO_THUMBNAIL_SESSION_OPEN.getWhat()) {
                        Object obj2 = message.obj;
                        if (obj2 instanceof xe2) {
                            xe2 = (xe2) obj2;
                        } else {
                            xe2 = null;
                        }
                        if (xe2 != null) {
                            xe2 xe29 = this.e;
                            if (xe29 != null) {
                                this.d = xe2;
                                xe2.c(xe29);
                                kg8.A("MultiBrightenAreaStateMachine", "Session " + xe2 + " successfully inherited form " + xe29);
                                IBrightenSession.ChannelState channelState2 = IBrightenSession.ChannelState.THUMBNAIL;
                                multiBrightenAreaStateMachine.j = channelState2;
                                a6a.g(i2, channelState2);
                            }
                            this.e = null;
                        }
                    } else {
                        int what2 = BrightenMessage.ENTER_EDIT_PAGE.getWhat();
                        HashMap hashMap = this.f6205a;
                        b bVar = this.c;
                        if (i == what2) {
                            int what3 = brightenMessage.getWhat();
                            kg8.z(bVar.e, null, new a(this, bVar, what3));
                            hashMap.put(Integer.valueOf(what3), Boolean.TRUE);
                            xe2 xe210 = this.d;
                            if (xe210 != null) {
                                xe210.reset();
                            }
                        } else if (i == BrightenMessage.EXIT_EDIT_PAGE.getWhat()) {
                            int what4 = brightenMessage.getWhat();
                            kg8.z(bVar.e, null, new c(this, bVar, what4));
                            hashMap.put(Integer.valueOf(what4), Boolean.FALSE);
                        } else {
                            super.c(message);
                            return false;
                        }
                    }
                }
            }
            return true;
        }
    }

    /* compiled from: MultiBrightenAreaStateMachine.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class h {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f14153a;

        static {
            int[] iArr = new int[IScreen.BrightenScene.values().length];
            try {
                iArr[IScreen.BrightenScene.PHOTO_PAGE_HDR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f14153a = iArr;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r7v0, resolved type: kotlin.jvm.functions.Function2<? super com.oplus.gallery.framework.abilities.hardware.IScreen$BrightenScene, ? super java.lang.Integer, ? extends java.util.List<? extends com.oplus.aiunit.vision.xe2>> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public MultiBrightenAreaStateMachine(int r6, kotlin.jvm.functions.Function2<? super com.oplus.gallery.framework.abilities.hardware.IScreen.BrightenScene, ? super java.lang.Integer, ? extends java.util.List<? extends com.oplus.aiunit.vision.xe2>> r7, com.oplus.aiunit.vision.ze2 r8, com.oplus.aiunit.vision.a6a r9) {
        /*
            r5 = this;
            java.lang.String r0 = "sessionGetter"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "indexFactory"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "channelStateChangeNotifier"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            android.os.Looper r0 = android.os.Looper.getMainLooper()
            java.lang.String r1 = "getMainLooper(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            r5.<init>(r6, r0)
            r5.f = r6
            r5.g = r7
            r5.h = r8
            r5.i = r9
            com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession$ChannelState r6 = com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession.ChannelState.INITIAL
            r5.j = r6
            com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine$a r6 = new com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine$a
            r6.<init>(r5)
            r5.k = r6
            com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine$e r7 = new com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine$e
            r7.<init>(r5)
            r5.l = r7
            com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine$f r8 = new com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine$f
            r8.<init>(r5)
            r5.m = r8
            com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine$g r9 = new com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine$g
            r9.<init>(r5)
            r5.n = r9
            com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine$d r0 = new com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine$d
            r0.<init>(r5)
            r5.o = r0
            com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine$b r1 = new com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine$b
            r1.<init>(r5)
            r5.p = r1
            com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine$c r2 = new com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine$c
            r2.<init>(r5)
            r5.q = r2
            com.oplus.aiunit.vision.o7l$c r3 = r5.b
            java.lang.Object r4 = com.oplus.aiunit.vision.o7l.c.r
            r4 = 0
            r3.b(r6, r4)
            r5.a(r7, r6)
            r5.a(r8, r6)
            r5.a(r9, r6)
            r5.a(r0, r6)
            r5.a(r1, r0)
            r5.a(r2, r0)
            com.oplus.aiunit.vision.o7l$c r5 = r5.b
            r5.n = r6
            java.util.HashMap<com.oplus.aiunit.vision.k7l, com.oplus.aiunit.vision.o7l$c$c> r6 = r5.m
            java.util.Collection r7 = r6.values()
            java.util.Iterator r7 = r7.iterator()
            r8 = 0
            r9 = r8
        L_0x0083:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L_0x009b
            java.lang.Object r0 = r7.next()
            com.oplus.aiunit.vision.o7l$c$c r0 = (com.oplus.aiunit.vision.o7l.c.C0365c) r0
            r1 = r8
        L_0x0090:
            if (r0 == 0) goto L_0x0097
            com.oplus.aiunit.vision.o7l$c$c r0 = r0.b
            int r1 = r1 + 1
            goto L_0x0090
        L_0x0097:
            if (r9 >= r1) goto L_0x0083
            r9 = r1
            goto L_0x0083
        L_0x009b:
            com.oplus.aiunit.vision.o7l$c$c[] r7 = new com.oplus.aiunit.vision.o7l.c.C0365c[r9]
            r5.e = r7
            com.oplus.aiunit.vision.o7l$c$c[] r7 = new com.oplus.aiunit.vision.o7l.c.C0365c[r9]
            r5.g = r7
            com.oplus.aiunit.vision.k7l r7 = r5.n
            java.lang.Object r6 = r6.get(r7)
            com.oplus.aiunit.vision.o7l$c$c r6 = (com.oplus.aiunit.vision.o7l.c.C0365c) r6
        L_0x00ab:
            r5.h = r8
            if (r6 == 0) goto L_0x00b8
            com.oplus.aiunit.vision.o7l$c$c[] r7 = r5.g
            r7[r8] = r6
            com.oplus.aiunit.vision.o7l$c$c r6 = r6.b
            int r8 = r8 + 1
            goto L_0x00ab
        L_0x00b8:
            r6 = -1
            r5.f = r6
            r5.d()
            java.lang.Object r6 = com.oplus.aiunit.vision.o7l.c.r
            r7 = -2
            android.os.Message r6 = r5.obtainMessage(r7, r6)
            r5.sendMessageAtFrontOfQueue(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine.<init>(int, kotlin.jvm.functions.Function2, com.oplus.aiunit.vision.ze2, com.oplus.aiunit.vision.a6a):void");
    }

    public static final void i(MultiBrightenAreaStateMachine multiBrightenAreaStateMachine, int i) {
        o7l.c cVar = multiBrightenAreaStateMachine.b;
        if (cVar != null) {
            Iterator<Message> it = cVar.q.iterator();
            while (it.hasNext()) {
                if (it.next().what == i) {
                    it.remove();
                }
            }
        }
    }

    public static final void j(MultiBrightenAreaStateMachine multiBrightenAreaStateMachine, IBrightenSession.ChannelState channelState, d dVar) {
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getMain().getImmediate(), null, new ebd(multiBrightenAreaStateMachine, dVar, channelState, null), 2, null);
    }

    @Override // com.oplus.aiunit.vision.o7l
    public final String d(Message message) {
        Intrinsics.checkNotNullParameter(message, NotificationCompat.CATEGORY_MESSAGE);
        StringBuilder sb = new StringBuilder("msg = ");
        BrightenMessage.a aVar = BrightenMessage.Companion;
        int i = message.what;
        aVar.getClass();
        sb.append((BrightenMessage) BrightenMessage.messageArray.get(i, BrightenMessage.COMMON_DEFAULT));
        sb.append(", obj = ");
        sb.append(message.obj);
        sb.append(", arg1 = ");
        sb.append(message.arg1);
        sb.append(", arg2 = ");
        sb.append(message.arg2);
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }
}
