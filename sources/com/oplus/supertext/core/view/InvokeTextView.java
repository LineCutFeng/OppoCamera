package com.oplus.supertext.core.view;

import android.annotation.SuppressLint;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Canvas;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.widget.TextView;
import androidx.annotation.RequiresApi;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.app.NotificationCompat;
import androidx.webkit.internal.AssetHelper;
import com.customer.feedback.sdk.model.RequestData;
import com.oplus.aiunit.vision.b15;
import com.oplus.aiunit.vision.b31;
import com.oplus.aiunit.vision.c0c;
import com.oplus.aiunit.vision.cil;
import com.oplus.aiunit.vision.gjl;
import com.oplus.aiunit.vision.thl;
import com.oplus.aiunit.vision.xhl;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import com.oplus.supertext.core.data.LinkType;
import com.oplus.supertext.core.view.InvokeTextView;
import com.oplus.supertext.interfaces.ToolbarItem;
import com.oplus.supertext.ostatic.R$drawable;
import com.oplus.supertext.ostatic.R$id;
import com.oplus.supertext.ostatic.R$menu;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;

/* compiled from: InvokeTextView.kt */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002:\u00010B'\b\u0007\u0012\u0006\u0010)\u001a\u00020(\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*\u0012\b\b\u0002\u0010-\u001a\u00020,¢\u0006\u0004\b.\u0010/J\u0010\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005J\b\u0010\n\u001a\u00020\tH\u0014J\u0014\u0010\u000e\u001a\u00020\u00072\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bJ\u000e\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000fJ\u000e\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\tJ\u000e\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0014R\u001b\u0010\u001c\u001a\u00020\u00178BX\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001b\u0010!\u001a\u00020\u001d8BX\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001f\u0010 R\u001b\u0010$\u001a\u00020\u001d8BX\u0002¢\u0006\f\n\u0004\b\"\u0010\u0019\u001a\u0004\b#\u0010 R\u001b\u0010'\u001a\u00020\u001d8BX\u0002¢\u0006\f\n\u0004\b%\u0010\u0019\u001a\u0004\b&\u0010 ¨\u00061"}, d2 = {"Lcom/oplus/supertext/core/view/InvokeTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "Lkotlin/properties/ReadWriteProperty;", "", "", "Lcom/oplus/aiunit/vision/thl;", RequestData.TYPE_MODEL, "", "setModel", "", "getDefaultEditable", "", "Lcom/oplus/aiunit/vision/cil;", "listeners", "setSuperTextEventListeners", "Lcom/oplus/supertext/core/view/InvokeTextView$a;", "onClickToolItem", "setOnClickToolItem", "change", "setMenuChange", "Lcom/oplus/aiunit/vision/b15;", "customMenu", "setCustomMenu", "Landroid/content/ClipboardManager;", "m", "Lkotlin/Lazy;", "getClipboard", "()Landroid/content/ClipboardManager;", "clipboard", "Landroid/view/ActionMode$Callback2;", "s", "getMCallbackWithSelectAll", "()Landroid/view/ActionMode$Callback2;", "mCallbackWithSelectAll", "t", "getMCallBackWithoutAll", "mCallBackWithoutAll", "u", "getMCallBackForMock", "mCallBackForMock", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", com.baidu.mapauto.auth.net.a.b, "ostatic_release"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nInvokeTextView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InvokeTextView.kt\ncom/oplus/supertext/core/view/InvokeTextView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,693:1\n1#2:694\n1855#3,2:695\n1855#3,2:697\n1855#3,2:699\n1855#3,2:701\n1855#3,2:703\n1855#3,2:705\n1855#3,2:707\n1855#3,2:709\n1855#3,2:711\n1855#3,2:713\n*S KotlinDebug\n*F\n+ 1 InvokeTextView.kt\ncom/oplus/supertext/core/view/InvokeTextView\n*L\n654#1:695,2\n660#1:697,2\n664#1:699,2\n569#1:701,2\n581#1:703,2\n596#1:705,2\n603#1:707,2\n618#1:709,2\n626#1:711,2\n634#1:713,2\n*E\n"})
/* loaded from: classes5.dex */
public final class InvokeTextView extends AppCompatTextView implements ReadWriteProperty<Object, String> {
    public static final /* synthetic */ int v = 0;

    /* renamed from: a  reason: collision with root package name */
    public final Context f16007a;
    public final Handler b;
    public boolean c;
    public Object d;
    public Method e;
    public TextView f;
    public Method g;
    public float h;
    public float i;
    public thl j;
    public a k;
    public List<? extends cil> l;
    public final Lazy m;
    public b15 n;
    public boolean o;
    public LinkType p;
    public int q;
    public long r;
    public final Lazy s;
    public final Lazy t;
    public final Lazy u;

    /* compiled from: InvokeTextView.kt */
    /* loaded from: classes5.dex */
    public interface a {
        void a();

        void b();

        void c();

        void d(String str);
    }

    /* compiled from: InvokeTextView.kt */
    /* loaded from: classes5.dex */
    public static final class b extends Lambda implements Function0<ClipboardManager> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ClipboardManager invoke() {
            Object systemService = this.$context.getSystemService("clipboard");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
            return (ClipboardManager) systemService;
        }
    }

    /* compiled from: InvokeTextView.kt */
    /* loaded from: classes5.dex */
    public static final class c extends Lambda implements Function0<a> {
        final /* synthetic */ InvokeTextView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(InvokeTextView invokeTextView) {
            super(0);
            this.this$0 = invokeTextView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a(this.this$0);
        }

        /* compiled from: InvokeTextView.kt */
        /* loaded from: classes5.dex */
        public static final class a extends ActionMode.Callback2 {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ InvokeTextView f16008a;

            public a(InvokeTextView invokeTextView) {
                this.f16008a = invokeTextView;
            }

            @Override // android.view.ActionMode.Callback
            public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
                if (menuItem == null || actionMode == null) {
                    return false;
                }
                InvokeTextView.a(actionMode, menuItem, this.f16008a);
                return false;
            }

            @Override // android.view.ActionMode.Callback
            public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
                return true;
            }

            @Override // android.view.ActionMode.Callback
            public final boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
                return false;
            }

            @Override // android.view.ActionMode.Callback
            public final void onDestroyActionMode(ActionMode actionMode) {
            }
        }
    }

    /* compiled from: InvokeTextView.kt */
    /* loaded from: classes5.dex */
    public static final class d extends Lambda implements Function0<a> {
        final /* synthetic */ InvokeTextView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(InvokeTextView invokeTextView) {
            super(0);
            this.this$0 = invokeTextView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a(this.this$0);
        }

        /* compiled from: InvokeTextView.kt */
        /* loaded from: classes5.dex */
        public static final class a extends ActionMode.Callback2 {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ InvokeTextView f16009a;

            public a(InvokeTextView invokeTextView) {
                this.f16009a = invokeTextView;
            }

            @Override // android.view.ActionMode.Callback
            public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
                if (menuItem == null || actionMode == null) {
                    return false;
                }
                InvokeTextView.a(actionMode, menuItem, this.f16009a);
                return false;
            }

            @Override // android.view.ActionMode.Callback
            public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
                InvokeTextView.b(this.f16009a, actionMode, menu, false);
                return true;
            }

            @Override // android.view.ActionMode.Callback
            public final boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
                return false;
            }

            @Override // android.view.ActionMode.Callback
            public final void onDestroyActionMode(ActionMode actionMode) {
            }
        }
    }

    /* compiled from: InvokeTextView.kt */
    /* loaded from: classes5.dex */
    public static final class e extends Lambda implements Function0<a> {
        final /* synthetic */ InvokeTextView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(InvokeTextView invokeTextView) {
            super(0);
            this.this$0 = invokeTextView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a(this.this$0);
        }

        /* compiled from: InvokeTextView.kt */
        /* loaded from: classes5.dex */
        public static final class a extends ActionMode.Callback2 {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ InvokeTextView f16010a;

            public a(InvokeTextView invokeTextView) {
                this.f16010a = invokeTextView;
            }

            @Override // android.view.ActionMode.Callback
            public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
                if (menuItem == null || actionMode == null) {
                    return false;
                }
                InvokeTextView.a(actionMode, menuItem, this.f16010a);
                return false;
            }

            @Override // android.view.ActionMode.Callback
            public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
                InvokeTextView.b(this.f16010a, actionMode, menu, true);
                return true;
            }

            @Override // android.view.ActionMode.Callback
            public final boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
                return false;
            }

            @Override // android.view.ActionMode.Callback
            public final void onDestroyActionMode(ActionMode actionMode) {
            }
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public InvokeTextView(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final void a(ActionMode actionMode, MenuItem menuItem, InvokeTextView invokeTextView) {
        invokeTextView.getClass();
        c0c.a("InvokeTextView", "ID: " + menuItem + ",  order = " + menuItem.getOrder());
        invokeTextView.post(new Runnable(actionMode, menuItem, invokeTextView) { // from class: com.oplus.aiunit.vision.h9b

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ MenuItem f4979a;
            public final /* synthetic */ InvokeTextView b;
            public final /* synthetic */ ActionMode c;

            {
                this.f4979a = r2;
                this.b = r3;
                this.c = r1;
            }

            @Override // java.lang.Runnable
            public final void run() {
                boolean z;
                InvokeTextView.a aVar;
                String d2;
                String str;
                String d3;
                String m;
                int i = InvokeTextView.v;
                MenuItem menuItem2 = this.f4979a;
                Intrinsics.checkNotNullParameter(menuItem2, "$item");
                InvokeTextView invokeTextView2 = this.b;
                Intrinsics.checkNotNullParameter(invokeTextView2, "this$0");
                ActionMode actionMode2 = this.c;
                Intrinsics.checkNotNullParameter(actionMode2, "$mode");
                int itemId = menuItem2.getItemId();
                if (itemId == R$id.self_select_all || itemId == 16908319) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    InvokeTextView.a aVar2 = invokeTextView2.k;
                    if (aVar2 != null) {
                        aVar2.b();
                    }
                    List<? extends cil> list = invokeTextView2.l;
                    if (list != null) {
                        for (cil cil : list) {
                            cil.c(ToolbarItem.SELECT_ALL);
                        }
                    }
                    if (xhl.a()) {
                        Context context = gjl.f4611a;
                        Context context2 = xhl.f12126a;
                        Intrinsics.checkNotNull(context2);
                        gjl.b(context2, "type", "3");
                        return;
                    }
                    return;
                }
                String str2 = "";
                if (itemId == 16908321) {
                    thl thl = invokeTextView2.j;
                    if (!(thl == null || (d3 = thl.d()) == null)) {
                        if (!TextUtils.isEmpty(d3)) {
                            invokeTextView2.c(d3);
                        } else {
                            thl thl2 = invokeTextView2.j;
                            if (!(thl2 == null || (m = thl2.m()) == null)) {
                                str2 = m;
                            }
                            invokeTextView2.c(str2);
                        }
                    }
                    InvokeTextView.a aVar3 = invokeTextView2.k;
                    if (aVar3 != null) {
                        aVar3.c();
                    }
                    List<? extends cil> list2 = invokeTextView2.l;
                    if (list2 != null) {
                        for (cil cil2 : list2) {
                            cil2.c(ToolbarItem.COPY);
                        }
                    }
                    if (xhl.a()) {
                        Context context3 = gjl.f4611a;
                        Context context4 = xhl.f12126a;
                        Intrinsics.checkNotNull(context4);
                        gjl.b(context4, "type", "1");
                    }
                } else if (itemId == R$id.self_share) {
                    thl thl3 = invokeTextView2.j;
                    if (!(thl3 == null || (d2 = thl3.d()) == null)) {
                        Intent intent = new Intent("android.intent.action.SEND");
                        intent.setType(AssetHelper.DEFAULT_MIME_TYPE);
                        if (TextUtils.isEmpty(d2)) {
                            thl thl4 = invokeTextView2.j;
                            if (thl4 == null || (str = thl4.m()) == null) {
                                str = str2;
                            }
                            intent.putExtra("android.intent.extra.TEXT", str);
                        } else {
                            intent.putExtra("android.intent.extra.TEXT", d2);
                        }
                        invokeTextView2.f16007a.startActivity(Intent.createChooser(intent, str2));
                    }
                    InvokeTextView.a aVar4 = invokeTextView2.k;
                    if (aVar4 != null) {
                        aVar4.a();
                    }
                    List<? extends cil> list3 = invokeTextView2.l;
                    if (list3 != null) {
                        for (cil cil3 : list3) {
                            cil3.c(ToolbarItem.SHARE);
                        }
                    }
                    if (xhl.a()) {
                        Context context5 = gjl.f4611a;
                        Context context6 = xhl.f12126a;
                        Intrinsics.checkNotNull(context6);
                        gjl.b(context6, "type", "2");
                    }
                } else if (itemId == R$id.self_search) {
                    thl thl5 = invokeTextView2.j;
                    if (!(thl5 == null || (aVar = invokeTextView2.k) == null)) {
                        aVar.d(thl5.d());
                    }
                    List<? extends cil> list4 = invokeTextView2.l;
                    if (list4 != null) {
                        for (cil cil4 : list4) {
                            cil4.c(ToolbarItem.SEARCH);
                        }
                    }
                    if (xhl.a()) {
                        Context context7 = gjl.f4611a;
                        Context context8 = xhl.f12126a;
                        Intrinsics.checkNotNull(context8);
                        gjl.b(context8, "type", "4");
                    }
                } else {
                    b15 b15 = invokeTextView2.n;
                    if (b15 == null || menuItem2.getItemId() != b15.f2176a) {
                        c0c.a("InvokeTextView", "no need handle action");
                        if (menuItem2.getOrder() == 0) {
                            int size = actionMode2.getMenu().size();
                            if (size == 4) {
                                List<? extends cil> list5 = invokeTextView2.l;
                                if (list5 != null) {
                                    for (cil cil5 : list5) {
                                        cil5.c(ToolbarItem.OPEN_URL);
                                    }
                                }
                                if (xhl.a()) {
                                    Context context9 = gjl.f4611a;
                                    Context context10 = xhl.f12126a;
                                    Intrinsics.checkNotNull(context10);
                                    gjl.b(context10, "type", TrackHelper.VALUE_SOURCE_QQ_0);
                                    Context context11 = xhl.f12126a;
                                    Intrinsics.checkNotNull(context11);
                                    gjl.d(context11, "web_url", xhl.b.get(ToolbarItem.OPEN_URL));
                                }
                            } else if (size == 5) {
                                List<? extends cil> list6 = invokeTextView2.l;
                                if (list6 != null) {
                                    for (cil cil6 : list6) {
                                        cil6.c(ToolbarItem.SEND_EMAIL);
                                    }
                                }
                                if (xhl.a()) {
                                    Context context12 = gjl.f4611a;
                                    Context context13 = xhl.f12126a;
                                    Intrinsics.checkNotNull(context13);
                                    gjl.b(context13, "type", "7");
                                    Context context14 = xhl.f12126a;
                                    Intrinsics.checkNotNull(context14);
                                    gjl.d(context14, NotificationCompat.CATEGORY_EMAIL, xhl.b.get(ToolbarItem.SEND_EMAIL));
                                }
                            } else if (size == 6) {
                                List<? extends cil> list7 = invokeTextView2.l;
                                if (list7 != null) {
                                    for (cil cil7 : list7) {
                                        cil7.c(ToolbarItem.DIAL);
                                    }
                                }
                                if (xhl.a()) {
                                    Context context15 = gjl.f4611a;
                                    Context context16 = xhl.f12126a;
                                    Intrinsics.checkNotNull(context16);
                                    gjl.b(context16, "type", TrackHelper.VALUE_SOURCE_QQ_1);
                                    Context context17 = xhl.f12126a;
                                    Intrinsics.checkNotNull(context17);
                                    gjl.d(context17, "phone_number", xhl.b.get(ToolbarItem.DIAL));
                                }
                            }
                        } else {
                            int size2 = actionMode2.getMenu().size();
                            if (size2 != 5) {
                                if (size2 == 6) {
                                    if (menuItem2.getOrder() == 51) {
                                        List<? extends cil> list8 = invokeTextView2.l;
                                        if (list8 != null) {
                                            for (cil cil8 : list8) {
                                                cil8.c(ToolbarItem.SEND_MESSAGE);
                                            }
                                        }
                                        if (xhl.a()) {
                                            Context context18 = gjl.f4611a;
                                            Context context19 = xhl.f12126a;
                                            Intrinsics.checkNotNull(context19);
                                            gjl.b(context19, "type", TrackHelper.VALUE_SOURCE_DD);
                                            Context context20 = xhl.f12126a;
                                            Intrinsics.checkNotNull(context20);
                                            gjl.d(context20, "phone_number", xhl.b.get(ToolbarItem.SEND_MESSAGE));
                                        }
                                    }
                                    if (menuItem2.getOrder() == 50) {
                                        List<? extends cil> list9 = invokeTextView2.l;
                                        if (list9 != null) {
                                            for (cil cil9 : list9) {
                                                cil9.c(ToolbarItem.SAVE_CONTACT);
                                            }
                                        }
                                        if (xhl.a()) {
                                            Context context21 = gjl.f4611a;
                                            Context context22 = xhl.f12126a;
                                            Intrinsics.checkNotNull(context22);
                                            gjl.b(context22, "type", "8");
                                            Context context23 = xhl.f12126a;
                                            Intrinsics.checkNotNull(context23);
                                            gjl.d(context23, "phone_number", xhl.b.get(ToolbarItem.SAVE_CONTACT));
                                        }
                                    }
                                }
                            } else if (menuItem2.getOrder() == 50) {
                                List<? extends cil> list10 = invokeTextView2.l;
                                if (list10 != null) {
                                    for (cil cil10 : list10) {
                                        cil10.c(ToolbarItem.SAVE_CONTACT);
                                    }
                                }
                                if (xhl.a()) {
                                    Context context24 = gjl.f4611a;
                                    Context context25 = xhl.f12126a;
                                    Intrinsics.checkNotNull(context25);
                                    gjl.b(context25, "type", "8");
                                    Context context26 = xhl.f12126a;
                                    Intrinsics.checkNotNull(context26);
                                    gjl.d(context26, NotificationCompat.CATEGORY_EMAIL, xhl.b.get(ToolbarItem.SAVE_CONTACT));
                                }
                            }
                        }
                    } else {
                        b15.d.a();
                        invokeTextView2.d();
                    }
                }
            }
        });
    }

    public static final void b(InvokeTextView invokeTextView, ActionMode actionMode, Menu menu, boolean z) {
        MenuInflater menuInflater;
        int i;
        invokeTextView.getClass();
        if (menu != null) {
            menu.removeItem(16908341);
            if (!(actionMode == null || (menuInflater = actionMode.getMenuInflater()) == null)) {
                if (z) {
                    i = R$menu.selection_all_text_view_tool;
                } else {
                    i = R$menu.selection_text_view_tool;
                }
                menuInflater.inflate(i, menu);
            }
            b15 b15 = invokeTextView.n;
            if (b15 != null) {
                menu.add(0, b15.f2176a, b15.c, b15.b);
            }
        }
    }

    private final ClipboardManager getClipboard() {
        return (ClipboardManager) this.m.getValue();
    }

    private final ActionMode.Callback2 getMCallBackForMock() {
        return (ActionMode.Callback2) this.u.getValue();
    }

    private final ActionMode.Callback2 getMCallBackWithoutAll() {
        return (ActionMode.Callback2) this.t.getValue();
    }

    private final ActionMode.Callback2 getMCallbackWithSelectAll() {
        return (ActionMode.Callback2) this.s.getValue();
    }

    @SuppressLint({"ClipboardManagerDetector"})
    public final void c(String str) {
        Object obj;
        if (!TextUtils.isEmpty(str)) {
            ClipData newPlainText = ClipData.newPlainText(null, str);
            try {
                Result.Companion companion = Result.Companion;
                getClipboard().setPrimaryClip(newPlainText);
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r1 = Result.m102exceptionOrNullimpl(obj);
            if (r1 != null) {
                c0c.b("InvokeTextView", "copyToClipboard error=" + r1);
            }
        }
    }

    public final void d() {
        if (this.c && getVisibility() != 4) {
            c0c.c("InvokeTextView", "hideTextTool");
            setVisibility(4);
        }
    }

    public final void e() {
        Intrinsics.checkNotNullExpressionValue(AppCompatTextView.class, "forName(...)");
        Field declaredField = AppCompatTextView.class.getDeclaredField("mTextClassifierHelper");
        declaredField.setAccessible(true);
        Intrinsics.checkNotNullExpressionValue(declaredField, "apply(...)");
        Object obj = declaredField.get(this);
        Class<?> type = declaredField.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        Field declaredField2 = type.getDeclaredField("mTextView");
        declaredField2.setAccessible(true);
        Intrinsics.checkNotNullExpressionValue(declaredField2, "apply(...)");
        Object obj2 = declaredField2.get(obj);
        Class<?> type2 = declaredField2.getType();
        Intrinsics.checkNotNullExpressionValue(type2, "getType(...)");
        Field declaredField3 = type2.getDeclaredField("mEditor");
        declaredField3.setAccessible(true);
        Intrinsics.checkNotNullExpressionValue(declaredField3, "apply(...)");
        Object obj3 = declaredField3.get(obj2);
        Class<?> type3 = declaredField3.getType();
        Intrinsics.checkNotNullExpressionValue(type3, "getType(...)");
        Field declaredField4 = type3.getDeclaredField("mSelectionModifierCursorController");
        declaredField4.setAccessible(true);
        Intrinsics.checkNotNullExpressionValue(declaredField4, "apply(...)");
        Object obj4 = declaredField4.get(obj3);
        this.d = obj4;
        if (obj4 == null) {
            c0c.b("InvokeTextView", "mSelectionModifierCursorController is null, return");
            return;
        }
        Class<?> type4 = declaredField4.getType();
        Intrinsics.checkNotNullExpressionValue(type4, "getType(...)");
        Method declaredMethod = type4.getDeclaredMethod("hide", new Class[0]);
        declaredMethod.setAccessible(true);
        this.e = declaredMethod;
        c0c.a("InvokeTextView", "hide start");
        declaredMethod.invoke(obj4, new Object[0]);
        c0c.a("InvokeTextView", "hide end");
    }

    public final void f() {
        Object obj;
        c0c.a("InvokeTextView", "invokeStartInsertionActionMode start ");
        try {
            Result.Companion companion = Result.Companion;
            if (this.g == null || this.f == null) {
                g();
            } else {
                c0c.a("InvokeTextView", "invokeStartInsertionActionMode, no need invoke field");
                Method method = this.g;
                if (method != null) {
                    method.invoke(null, this.f);
                }
            }
            c0c.a("InvokeTextView", "invokeStartInsertionActionMode end");
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r4 = Result.m102exceptionOrNullimpl(obj);
        if (r4 != null) {
            c0c.b("InvokeTextView", "invokeStartInsertionActionMode err = " + r4.getMessage());
        }
    }

    public final void g() {
        c0c.a("InvokeTextView", "invokeStartInsertionActionModeInner");
        if (this.f == null) {
            Intrinsics.checkNotNullExpressionValue(AppCompatTextView.class, "forName(...)");
            Field declaredField = AppCompatTextView.class.getDeclaredField("mTextClassifierHelper");
            declaredField.setAccessible(true);
            Intrinsics.checkNotNullExpressionValue(declaredField, "apply(...)");
            Object obj = declaredField.get(this);
            Class<?> type = declaredField.getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            Field declaredField2 = type.getDeclaredField("mTextView");
            declaredField2.setAccessible(true);
            Intrinsics.checkNotNullExpressionValue(declaredField2, "apply(...)");
            this.f = (TextView) declaredField2.get(obj);
        }
        Class<?> cls = Class.forName("android.widget.OplusSuperTextHelper");
        Intrinsics.checkNotNullExpressionValue(cls, "forName(...)");
        Method method = cls.getMethod("startInsertionActionMode", TextView.class);
        this.g = method;
        if (method != null) {
            method.invoke(null, this.f);
        }
    }

    @Override // android.widget.TextView
    public boolean getDefaultEditable() {
        return false;
    }

    @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
    public final Object getValue(Object obj, KProperty kProperty) {
        Intrinsics.checkNotNullParameter(kProperty, "property");
        return (String) getText();
    }

    public final void h(String str, boolean z, boolean z2, LinkType linkType) {
        ActionMode.Callback2 callback2;
        String str2;
        Intrinsics.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
        Intrinsics.checkNotNullParameter(linkType, "linkType");
        setTextIsSelectable(true);
        if (this.c) {
            setTranslationX(0.0f - this.h);
            setTranslationY(0.0f - this.i);
            if (getVisibility() != 0) {
                setVisibility(0);
            }
        } else {
            c0c.b("InvokeTextView", "please attach window");
        }
        if (xhl.a()) {
            Context context = gjl.f4611a;
            Context context2 = xhl.f12126a;
            Intrinsics.checkNotNull(context2);
            gjl.b(context2, "type_appear", "2");
        }
        this.o = z2;
        this.p = linkType;
        if (z2) {
            if (z) {
                str2 = StringsKt.trim((CharSequence) str).toString() + ' ';
            } else {
                str2 = StringsKt.trim((CharSequence) str).toString();
            }
            setText(str2);
            setCustomInsertionActionModeCallback(getMCallBackForMock());
            setCustomSelectionActionModeCallback(getCustomInsertionActionModeCallback());
            Handler handler = this.b;
            handler.postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.i9b
                public final /* synthetic */ float b = 0.0f;
                public final /* synthetic */ float c = 0.0f;

                @Override // java.lang.Runnable
                public final void run() {
                    float f = this.b;
                    float f2 = this.c;
                    int i = InvokeTextView.v;
                    InvokeTextView invokeTextView = InvokeTextView.this;
                    Intrinsics.checkNotNullParameter(invokeTextView, "this$0");
                    invokeTextView.getClass();
                    c0c.a("InvokeTextView", "mockDoubleClick start");
                    if (!invokeTextView.c) {
                        c0c.b("InvokeTextView", "not attach window");
                        return;
                    }
                    c0c.a("InvokeTextView", "event x = " + f + ", event y = " + f2);
                    long uptimeMillis = SystemClock.uptimeMillis();
                    invokeTextView.onTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 0, f, f2, 0));
                    long j = uptimeMillis + 10;
                    MotionEvent obtain = MotionEvent.obtain(j, j, 1, f, f2, 0);
                    Handler handler2 = invokeTextView.b;
                    handler2.postDelayed(new lgo(6, invokeTextView, obtain), 10);
                    long j2 = uptimeMillis + 60;
                    handler2.postDelayed(new ef3(1, invokeTextView, MotionEvent.obtain(j2, j2, 0, f, f2, 0)), 60);
                    long j3 = j2 + 10;
                    handler2.postDelayed(new ff3(2, invokeTextView, MotionEvent.obtain(j3, j3, 1, f, f2, 0)), 70);
                }
            }, 100);
            handler.postDelayed(new b31(this, 11), 500);
            return;
        }
        setText(str);
        if (z) {
            callback2 = getMCallbackWithSelectAll();
        } else {
            callback2 = getMCallBackWithoutAll();
        }
        setCustomInsertionActionModeCallback(callback2);
        setCustomSelectionActionModeCallback(getCustomInsertionActionModeCallback());
        try {
            Selection.setSelection((Spannable) getText(), 0, str.length());
        } catch (Exception e2) {
            c0c.b("InvokeTextView", "setSelection err = " + e2.getMessage() + ", msg = " + str);
        }
        f();
    }

    @Override // android.widget.TextView, android.view.View
    @RequiresApi(29)
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        c0c.a("InvokeTextView", "already attach to window");
        setVisibility(4);
        int i = R$drawable.whrite_handle_view;
        setTextSelectHandleLeft(i);
        setTextSelectHandleRight(i);
        setTextSize(5.0f);
        this.c = true;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b.removeCallbacksAndMessages(null);
        this.c = false;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(5, 5);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.h = ((float) getWidth()) * 0.5f;
        this.i = ((float) getHeight()) * 0.5f;
    }

    @Override // android.widget.TextView, android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        Integer num;
        StringBuilder sb = new StringBuilder("onTouchEvent isLink:");
        sb.append(this.o);
        sb.append(" isWeb:");
        LinkType linkType = this.p;
        LinkType linkType2 = LinkType.Web;
        if (linkType == linkType2) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        c0c.a("InvokeTextView", sb.toString());
        if (this.o && this.p == linkType2) {
            if (motionEvent != null) {
                num = Integer.valueOf(motionEvent.getAction());
            } else {
                num = null;
            }
            if (num != null && num.intValue() == 0) {
                long currentTimeMillis = System.currentTimeMillis();
                c0c.a("InvokeTextView", "sub clickTime:" + (currentTimeMillis - this.r));
                if (currentTimeMillis - this.r <= 100) {
                    this.q++;
                } else {
                    this.q = 1;
                }
                this.r = currentTimeMillis;
            } else if (num != null && num.intValue() == 1 && this.q == 2) {
                this.q = 0;
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean performLongClick() {
        return false;
    }

    public final void setCustomMenu(b15 b15) {
        Intrinsics.checkNotNullParameter(b15, "customMenu");
        this.n = b15;
    }

    public final void setModel(thl thl) {
        this.j = thl;
    }

    public final void setOnClickToolItem(a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "onClickToolItem");
        this.k = aVar;
    }

    public final void setSuperTextEventListeners(List<? extends cil> list) {
        Intrinsics.checkNotNullParameter(list, "listeners");
        this.l = list;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, kotlin.reflect.KProperty, java.lang.Object] */
    @Override // kotlin.properties.ReadWriteProperty
    public final void setValue(Object obj, KProperty kProperty, String str) {
        Intrinsics.checkNotNullParameter(kProperty, "property");
        setText(str);
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public InvokeTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.View
    public final boolean performLongClick(float f, float f2) {
        return false;
    }

    public /* synthetic */ InvokeTextView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public InvokeTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f16007a = context;
        this.m = LazyKt.lazy(new b(context));
        this.p = LinkType.None;
        this.f16007a = context;
        this.b = new Handler(Looper.getMainLooper());
        setOnDragListener(null);
        setVisibility(4);
        this.s = LazyKt.lazy(new e(this));
        this.t = LazyKt.lazy(new d(this));
        this.u = LazyKt.lazy(new c(this));
    }

    public final void setMenuChange(boolean z) {
    }
}
