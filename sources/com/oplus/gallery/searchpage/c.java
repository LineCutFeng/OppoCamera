package com.oplus.gallery.searchpage;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.widget.TextView;
import com.oplus.aiunit.vision.azk;
import com.oplus.aiunit.vision.bja;
import com.oplus.aiunit.vision.bzk;
import com.oplus.aiunit.vision.fd3;
import com.oplus.aiunit.vision.fel;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.n2l;
import com.oplus.aiunit.vision.ofd;
import com.oplus.aiunit.vision.q2i;
import com.oplus.aiunit.vision.qd1;
import com.oplus.aiunit.vision.rg0;
import com.oplus.aiunit.vision.wnb;
import com.oplus.aiunit.vision.yle;
import com.oplus.gallery.foundation.authorizing.ui.ListStatementBuilder;
import com.oplus.gallery.foundation.authorizing.ui.NormalStatementBuilder;
import com.oplus.gallery.framework.abilities.authorizing.R$string;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.searchpage.a;
import com.oplus.gallery.searchpage.c;
import com.support.dialog.R$style;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SearchPermissionHelper.kt */
@SourceDebugExtension({"SMAP\nSearchPermissionHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchPermissionHelper.kt\ncom/oplus/gallery/searchpage/SearchPermissionHelper\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,304:1\n29#2:305\n29#2:307\n81#3:306\n81#3:308\n*S KotlinDebug\n*F\n+ 1 SearchPermissionHelper.kt\ncom/oplus/gallery/searchpage/SearchPermissionHelper\n*L\n71#1:305\n144#1:307\n71#1:306\n144#1:308\n*E\n"})
/* loaded from: classes10.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    public boolean f15364a;
    public a b;
    public final bzk c = new bzk(this, 2);

    /* compiled from: SearchPermissionHelper.kt */
    /* loaded from: classes10.dex */
    public interface a {
    }

    /* compiled from: SearchPermissionHelper.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "showListPrivacyStatementDialog";
        }
    }

    /* compiled from: SearchPermissionHelper.kt */
    @SourceDebugExtension({"SMAP\nSearchPermissionHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchPermissionHelper.kt\ncom/oplus/gallery/searchpage/SearchPermissionHelper$showListPrivacyStatementDialog$2\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,304:1\n29#2:305\n81#3:306\n1855#4,2:307\n*S KotlinDebug\n*F\n+ 1 SearchPermissionHelper.kt\ncom/oplus/gallery/searchpage/SearchPermissionHelper$showListPrivacyStatementDialog$2\n*L\n222#1:305\n222#1:306\n223#1:307,2\n*E\n"})
    /* renamed from: com.oplus.gallery.searchpage.c$c  reason: collision with other inner class name */
    /* loaded from: classes10.dex */
    public static final class C0993c implements ListStatementBuilder.a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Activity f15365a;
        public final /* synthetic */ c b;

        public C0993c(Activity activity, c cVar) {
            this.f15365a = activity;
            this.b = cVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v2, types: [com.oplus.gallery.framework.app.GalleryApplication] */
        /* JADX WARN: Type inference failed for: r1v8 */
        @Override // com.oplus.gallery.foundation.authorizing.ui.ListStatementBuilder.a
        public final void a(ArrayList arrayList) {
            GalleryApplication galleryApplication;
            Object obj;
            Intrinsics.checkNotNullParameter(arrayList, "itemList");
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            Context applicationContext = this.f15365a.getApplicationContext();
            Throwable th = null;
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = th;
            }
            if (galleryApplication != 0) {
                obj = galleryApplication.a(bja.class);
            } else {
                obj = th;
            }
            bja bja = (bja) obj;
            if (bja != null) {
                try {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        wnb wnb = (wnb) it.next();
                        boolean z = wnb.c;
                        String str = wnb.d;
                        if (z) {
                            bja.r8(str);
                            if (!Intrinsics.areEqual(str, "authorize_face_scan")) {
                                booleanRef.element = true;
                            }
                        }
                    }
                    Unit unit = Unit.INSTANCE;
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            }
            kg8.c("SearchPermissionHelper", 3, new d(booleanRef));
            c cVar = this.b;
            a aVar = cVar.b;
            if (aVar != null) {
                ((a) aVar).a(booleanRef.element);
            }
            cVar.f15364a = false;
        }
    }

    /* compiled from: SearchPermissionHelper.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "showPrivacyStatementDialog";
        }
    }

    public static n2l a(Activity activity, boolean z) {
        if (z) {
            return new n2l(R$string.authorizing_check_details_msg_1, new int[]{R$string.authorizing_privacy_policy}, new n2l.a[]{new q2i(activity, 2)}, 8);
        }
        return new n2l(R$string.authorizing_check_details_msg_2, new int[]{R$string.authorizing_privacy_policy, R$string.authorizing_privacy_sharing_list}, new n2l.a[]{new rg0(activity, 3), new fd3(activity, 2)}, 8);
    }

    public final void b(Activity activity, boolean z, boolean z2, boolean z3) {
        kg8.c("SearchPermissionHelper", 3, b.INSTANCE);
        int i = R$string.authorizing_agree_use_of_batch_privacy_statement;
        int i2 = R$string.authorizing_privacy_policy;
        String string = activity.getString(i2);
        int i3 = R$string.authorizing_privacy_sharing_list;
        CharSequence a2 = new fel(activity.getString(i, string, activity.getString(i3)), new int[]{i2, i3}, new fel.a[]{new qd1(activity), new yle(activity)}).a(activity);
        ArrayList arrayList = new ArrayList();
        if (!z) {
            String string2 = activity.getString(R$string.authorizing_person_album_sub_title);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String string3 = activity.getString(R$string.authorizing_person_album_sub_statement);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            arrayList.add(new wnb(string2, string3, false, "authorize_face_scan"));
        }
        if (!z2) {
            String string4 = activity.getString(R$string.authorizing_location_resolve_sub_title);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            String string5 = activity.getString(R$string.authorizing_location_resolve_sub_statement);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            arrayList.add(new wnb(string4, string5, false, "authorize_location_resolve"));
        }
        if (z3) {
            String string6 = activity.getString(R$string.authorizing_text_search_sub_title);
            Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
            String string7 = activity.getString(R$string.authorizing_text_search_sub_statement);
            Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
            arrayList.add(new wnb(string6, string7, false, "authorize_text_ocr_service"));
        }
        ListStatementBuilder listStatementBuilder = new ListStatementBuilder(activity, R$style.COUIAlertDialog_BottomWarning);
        TextView textView = listStatementBuilder.d;
        if (textView != null) {
            textView.setText(a2);
        }
        listStatementBuilder.a(arrayList);
        listStatementBuilder.c(com.oplus.gallery.foundation.authorizing.R$string.authorizing_agree_use_of_batch_privacy_title);
        listStatementBuilder.b(com.oplus.gallery.foundation.authorizing.R$string.authorizing_option_agree_and_use, new C0993c(activity, this));
        listStatementBuilder.setNegativeButton(com.oplus.gallery.foundation.authorizing.R$string.authorizing_option_disagree, (DialogInterface.OnClickListener) new azk(this, 3)).setOnKeyListener(this.c).show();
        this.f15364a = true;
    }

    public final void c(Activity activity, boolean z, boolean z2, boolean z3) {
        n2l n2l;
        int i;
        kg8.c("SearchPermissionHelper", 3, d.INSTANCE);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        if (!z) {
            i = R$string.authorizing_person_album_statement;
            n2l = a(activity, true);
            objectRef.element = "authorize_face_scan";
            booleanRef.element = false;
        } else if (!z2) {
            i = R$string.authorizing_location_resolve_statement;
            n2l = a(activity, false);
            objectRef.element = "authorize_location_resolve";
        } else if (z3) {
            i = R$string.authorizing_text_search_statement;
            n2l = a(activity, false);
            objectRef.element = "authorize_text_ocr_service";
        } else {
            return;
        }
        NormalStatementBuilder normalStatementBuilder = new NormalStatementBuilder(activity, R$style.COUIAlertDialog_BottomWarning);
        normalStatementBuilder.a(new n2l(i, (int[]) null, (n2l.a[]) null, 8).a(activity));
        normalStatementBuilder.b(n2l.a(activity));
        normalStatementBuilder.mo84setTitle(com.oplus.gallery.foundation.authorizing.R$string.authorizing_agree_use_of_privacy_title).setPositiveButton(com.oplus.gallery.foundation.authorizing.R$string.authorizing_option_agree_and_use, (DialogInterface.OnClickListener) new DialogInterface.OnClickListener(activity, this, booleanRef, objectRef) { // from class: com.oplus.aiunit.vision.fkj

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Activity f4178a;
            public final /* synthetic */ c b;
            public final /* synthetic */ Ref.BooleanRef c;
            public final /* synthetic */ Ref.ObjectRef d;

            {
                this.f4178a = r1;
                this.b = r2;
                this.c = r3;
                this.d = r4;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX DEBUG: Type inference failed for r3v3. Raw type applied. Possible types: T */
            /* JADX WARN: Type inference failed for: r4v6, types: [com.oplus.gallery.framework.app.GalleryApplication] */
            /* JADX WARN: Type inference failed for: r4v12 */
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                GalleryApplication galleryApplication;
                Object obj;
                Activity activity2 = this.f4178a;
                Intrinsics.checkNotNullParameter(activity2, "$activity");
                c cVar = this.b;
                Intrinsics.checkNotNullParameter(cVar, "this$0");
                Ref.BooleanRef booleanRef2 = this.c;
                Intrinsics.checkNotNullParameter(booleanRef2, "$shouldGrantNetworkPermission");
                Ref.ObjectRef objectRef2 = this.d;
                Intrinsics.checkNotNullParameter(objectRef2, "$authorizeKey");
                Context applicationContext = activity2.getApplicationContext();
                Throwable th = null;
                if (applicationContext instanceof GalleryApplication) {
                    galleryApplication = (GalleryApplication) applicationContext;
                } else {
                    galleryApplication = th;
                }
                if (galleryApplication != 0) {
                    obj = galleryApplication.a(bja.class);
                } else {
                    obj = th;
                }
                bja bja = (bja) obj;
                if (bja != null) {
                    try {
                        bja.r8((String) objectRef2.element);
                        Unit unit = Unit.INSTANCE;
                    } finally {
                        try {
                            throw th;
                        } finally {
                        }
                    }
                }
                c.a aVar = cVar.b;
                if (aVar != null) {
                    ((a) aVar).a(booleanRef2.element);
                }
                cVar.f15364a = false;
            }
        }).setNegativeButton(com.oplus.gallery.foundation.authorizing.R$string.authorizing_option_disagree, (DialogInterface.OnClickListener) new ofd(this, 2)).show();
        this.f15364a = true;
    }
}
