package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.VisibleForTesting;
import androidx.core.app.NotificationCompat;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: DataNotifier.kt */
@VisibleForTesting(otherwise = 3)
/* loaded from: classes8.dex */
public final class q45 {

    /* renamed from: a  reason: collision with root package name */
    public final HashMap<Uri, a> f8805a = new HashMap<>();
    public final Context b;
    public final Handler c;

    /* compiled from: DataNotifier.kt */
    @VisibleForTesting
    /* loaded from: classes8.dex */
    public static final class a extends dn9 {
        public final HashSet<u93> b = new HashSet<>();
        public final HandlerC0405a c;

        /* compiled from: DataNotifier.kt */
        /* renamed from: com.oplus.aiunit.vision.q45$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public final class HandlerC0405a extends Handler {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ a f8806a;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public HandlerC0405a(a aVar, Looper looper) {
                super(looper);
                Intrinsics.checkNotNullParameter(looper, "looper");
                this.f8806a = aVar;
            }

            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                Pair pair;
                Intrinsics.checkNotNullParameter(message, NotificationCompat.CATEGORY_MESSAGE);
                a aVar = this.f8806a;
                synchronized (aVar.b) {
                    Iterator<u93> it = aVar.b.iterator();
                    while (it.hasNext()) {
                        u93 next = it.next();
                        Object obj = message.obj;
                        if (obj instanceof Pair) {
                            pair = (Pair) obj;
                        } else {
                            pair = null;
                        }
                        if (pair != null) {
                            ((Boolean) pair.getFirst()).booleanValue();
                            next.a((Uri) pair.getSecond());
                        }
                    }
                    Unit unit = Unit.INSTANCE;
                }
            }
        }

        /* compiled from: DataNotifier.kt */
        /* loaded from: classes8.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ Uri $uri;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(Uri uri) {
                super(0);
                this.$uri = uri;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "onChange: " + this.$uri;
            }
        }

        public a(Handler handler) {
            super(handler);
            Looper mainLooper = (handler == null || (mainLooper = handler.getLooper()) == null) ? Looper.getMainLooper() : mainLooper;
            Intrinsics.checkNotNull(mainLooper);
            this.c = new HandlerC0405a(this, mainLooper);
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z, Uri uri) {
            kg8.c("DataNotifier", 3, new b(uri));
            HandlerC0405a aVar = this.c;
            aVar.removeMessages(0);
            aVar.sendMessage(aVar.obtainMessage(0, new Pair(Boolean.valueOf(z), uri)));
        }
    }

    /* compiled from: DataNotifier.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function1<Uri, a> {
        final /* synthetic */ q45 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(q45 q45) {
            super(1);
            this.this$0 = q45;
        }

        public final a invoke(Uri uri) {
            Intrinsics.checkNotNullParameter(uri, "uri1");
            a aVar = new a(this.this$0.c);
            try {
                et4.a(this.this$0.b, uri, true, aVar);
            } catch (Exception e) {
                kg8.o("DataNotifier", "failed to register content observer!", e);
            }
            return aVar;
        }
    }

    public q45() {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        this.b = context;
        this.c = new Handler(context.getMainLooper());
    }

    public final void a(Uri uri, Uri uri2) {
        HashSet hashSet;
        Set<Uri> keySet = this.f8805a.keySet();
        Intrinsics.checkNotNullExpressionValue(keySet, "<get-keys>(...)");
        if (keySet.contains(uri) && !keySet.contains(uri2)) {
            a aVar = null;
            kg8.e("DataNotifier", "addSDCardNotifier, sdcardUri=" + uri2, null);
            a aVar2 = this.f8805a.get(uri);
            if (aVar2 != null) {
                synchronized (aVar2.b) {
                    hashSet = new HashSet();
                    hashSet.addAll(aVar2.b);
                }
                aVar = new a(this.c);
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    u93 u93 = (u93) it.next();
                    Intrinsics.checkNotNull(u93);
                    Intrinsics.checkNotNullParameter(u93, "notifier");
                    synchronized (aVar.b) {
                        aVar.b.add(u93);
                    }
                }
            }
            if (aVar != null) {
                et4.a(this.b, uri2, true, aVar);
                this.f8805a.put(uri2, aVar);
            }
        }
    }

    public final void b(Uri uri, u93 u93) {
        synchronized (this.f8805a) {
            a computeIfAbsent = this.f8805a.computeIfAbsent(uri, new hgc(new b(this), 1));
            Intrinsics.checkNotNullExpressionValue(computeIfAbsent, "computeIfAbsent(...)");
            a aVar = computeIfAbsent;
            aVar.getClass();
            Intrinsics.checkNotNullParameter(u93, "notifier");
            synchronized (aVar.b) {
                aVar.b.add(u93);
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0057, code lost:
        if (r4 == false) goto L_0x005a;
     */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x003b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c(android.net.Uri r8, android.net.Uri r9) {
        /*
            r7 = this;
            java.util.HashMap<android.net.Uri, com.oplus.aiunit.vision.q45$a> r0 = r7.f8805a
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L_0x000a:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x009d
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            android.net.Uri r2 = (android.net.Uri) r2
            r3 = 0
            if (r2 == 0) goto L_0x0038
            java.lang.String r4 = "content://media/[A-Za-z0-9]{4}-[A-Za-z0-9]{4}/images/media"
            boolean r5 = android.text.TextUtils.isEmpty(r4)
            if (r5 == 0) goto L_0x0028
            goto L_0x0038
        L_0x0028:
            java.lang.String r5 = r2.toString()
            boolean r6 = android.text.TextUtils.isEmpty(r5)
            if (r6 == 0) goto L_0x0033
            goto L_0x0038
        L_0x0033:
            boolean r4 = java.util.regex.Pattern.matches(r4, r5)
            goto L_0x0039
        L_0x0038:
            r4 = r3
        L_0x0039:
            if (r4 != 0) goto L_0x0059
            if (r2 == 0) goto L_0x0056
            java.lang.String r4 = "content://media/[A-Za-z0-9]{4}-[A-Za-z0-9]{4}/video/media"
            boolean r5 = android.text.TextUtils.isEmpty(r4)
            if (r5 == 0) goto L_0x0046
            goto L_0x0056
        L_0x0046:
            java.lang.String r5 = r2.toString()
            boolean r6 = android.text.TextUtils.isEmpty(r5)
            if (r6 == 0) goto L_0x0051
            goto L_0x0056
        L_0x0051:
            boolean r4 = java.util.regex.Pattern.matches(r4, r5)
            goto L_0x0057
        L_0x0056:
            r4 = r3
        L_0x0057:
            if (r4 == 0) goto L_0x005a
        L_0x0059:
            r3 = 1
        L_0x005a:
            if (r3 == 0) goto L_0x000a
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r8)
            if (r3 == 0) goto L_0x0068
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r9)
            if (r3 != 0) goto L_0x000a
        L_0x0068:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "removeRedundantSDCardNotifier, unregisterContentObserver uri = "
            r3.<init>(r4)
            r3.append(r2)
            java.lang.String r2 = " imageSDCardUri = "
            r3.append(r2)
            r3.append(r8)
            java.lang.String r2 = " videoSDCardUri = "
            r3.append(r2)
            r3.append(r9)
            java.lang.String r2 = r3.toString()
            r3 = 0
            java.lang.String r4 = "DataNotifier"
            com.oplus.aiunit.vision.kg8.e(r4, r2, r3)
            java.lang.Object r1 = r1.getValue()
            com.oplus.aiunit.vision.q45$a r1 = (com.oplus.aiunit.vision.q45.a) r1
            android.content.Context r2 = r7.b
            com.oplus.aiunit.vision.et4.b(r2, r1)
            r0.remove()
            goto L_0x000a
        L_0x009d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.q45.c(android.net.Uri, android.net.Uri):void");
    }
}
