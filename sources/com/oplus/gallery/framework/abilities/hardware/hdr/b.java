package com.oplus.gallery.framework.abilities.hardware.hdr;

import android.os.Looper;
import android.os.Message;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.k7l;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.o7l;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AbsBrightenStateMachine.kt */
/* loaded from: classes9.dex */
public abstract class b extends o7l {
    public final int d;
    public final String e = "MultiBrightenAreaStateMachine";

    /* compiled from: AbsBrightenStateMachine.kt */
    /* loaded from: classes9.dex */
    public abstract class a extends k7l {
        public final String b;
        public final /* synthetic */ b c;

        /* compiled from: AbsBrightenStateMachine.kt */
        /* renamed from: com.oplus.gallery.framework.abilities.hardware.hdr.b$a$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0795a extends Lambda implements Function0<String> {
            final /* synthetic */ Message $msg;
            final /* synthetic */ a this$0;
            final /* synthetic */ b this$1;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0795a(a aVar, b bVar, Message message) {
                super(0);
                this.this$0 = aVar;
                this.this$1 = bVar;
                this.$msg = message;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("[State: ");
                sb.append(this.this$0.b);
                sb.append("][Key: ");
                sb.append(this.this$1.d);
                sb.append("] message ");
                Message message = this.$msg;
                sb.append(message != null ? Integer.valueOf(message.what) : null);
                sb.append(" has been interrupted");
                return sb.toString();
            }
        }

        public a(b bVar, String str) {
            Intrinsics.checkNotNullParameter(str, "name");
            this.c = bVar;
            this.b = str;
        }

        @Override // com.oplus.aiunit.vision.k7l
        public void a() {
            b bVar = this.c;
            String str = bVar.e;
            kg8.e(str, "[State: " + this.b + "][Key: " + bVar.d + "] enter", null);
        }

        @Override // com.oplus.aiunit.vision.k7l
        public void b() {
            b bVar = this.c;
            String str = bVar.e;
            kg8.e(str, "[State: " + this.b + "][Key: " + bVar.d + "] exit", null);
        }

        @Override // com.oplus.aiunit.vision.k7l
        public boolean c(Message message) {
            Intrinsics.checkNotNullParameter(message, NotificationCompat.CATEGORY_MESSAGE);
            b bVar = this.c;
            String str = bVar.e;
            kg8.K(str, "[State: " + this.b + "][Key: " + bVar.d + "] receive message " + message.what + ", but not handle it", null);
            return false;
        }

        @Override // com.oplus.aiunit.vision.k7l
        public final boolean d(Message message) {
            boolean d = super.d(message);
            if (d) {
                b bVar = this.c;
                kg8.z(bVar.e, null, new C0795a(this, bVar, message));
            }
            return d;
        }

        @Override // com.oplus.aiunit.vision.k7l, com.oplus.aiunit.vision.vma
        public final String getName() {
            return this.b;
        }
    }

    /* compiled from: AbsBrightenStateMachine.kt */
    /* renamed from: com.oplus.gallery.framework.abilities.hardware.hdr.b$b  reason: collision with other inner class name */
    /* loaded from: classes9.dex */
    public static final class C0796b extends Lambda implements Function0<String> {
        final /* synthetic */ Message $message;
        final /* synthetic */ k7l $state;
        final /* synthetic */ b this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public C0796b(k7l k7l, b bVar, Message message) {
            super(0);
            this.$state = k7l;
            this.this$0 = bVar;
            this.$message = message;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[STATE: " + this.$state.getName() + "][Key: " + this.this$0.d + "] receive message : " + this.this$0.d(this.$message);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b(int i, Looper looper) {
        super(looper);
        Intrinsics.checkNotNullParameter("MultiBrightenAreaStateMachine", "stateMachineName");
        Intrinsics.checkNotNullParameter(looper, "looper");
        this.d = i;
    }

    public final void h(Message message, k7l k7l) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(k7l, "state");
        kg8.c(this.e, 3, new C0796b(k7l, this, message));
    }
}
