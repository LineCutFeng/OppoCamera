package com.oplus.aiunit.vision;

import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.oplus.gallery.foundation.util.collections.ExtraMap;
import com.oplus.gallery.photo_page.R$id;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoWidgetManagementViewModel.kt */
/* loaded from: classes8.dex */
public final class z2h extends lyg {
    public final PhotoViewModel c;
    public boolean f;
    public final MutableLiveData<a> d = new MutableLiveData<>();
    public final MutableLiveData<ExtraMap> e = new MutableLiveData<>();
    public final y2h g = new y2h(this, 0);

    /* compiled from: PhotoWidgetManagementViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a {
        public static final a h = new a(0);

        /* renamed from: a  reason: collision with root package name */
        public final boolean f12820a;
        public final String b;
        public final int c;
        public final String d;
        public final String e;
        public final int f;
        public final int g;

        public a() {
            this(0);
        }

        public final boolean equals(Object obj) {
            a aVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && this.f12820a == (aVar = (a) obj).f12820a && Intrinsics.areEqual(this.b, aVar.b) && this.c == aVar.c && Intrinsics.areEqual(this.d, aVar.d) && Intrinsics.areEqual(this.e, aVar.e) && this.f == aVar.f && this.g == aVar.g) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.g) + l65.a(this.f, nl.b(this.e, nl.b(this.d, l65.a(this.c, nl.b(this.b, Boolean.hashCode(this.f12820a) * 31, 31), 31), 31), 31), 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("PhotoFromWidgetState(isFromWidget=");
            sb.append(this.f12820a);
            sb.append(", widgetCode=");
            sb.append(this.b);
            sb.append(", widgetMode=");
            sb.append(this.c);
            sb.append(", trackModeName=");
            sb.append(this.d);
            sb.append(", widgetDisplayListId=");
            sb.append(this.e);
            sb.append(", removeFromWidgetListResId=");
            sb.append(this.f);
            sb.append(", allPhotoRemovedFromWidgetListResId=");
            return kj1.a(sb, this.g, ')');
        }

        public a(int i, int i2, int i3, String str, String str2, String str3, boolean z) {
            cx7.a(str, "widgetCode", str2, "trackModeName", str3, "widgetDisplayListId");
            this.f12820a = z;
            this.b = str;
            this.c = i;
            this.d = str2;
            this.e = str3;
            this.f = i2;
            this.g = i3;
        }

        public /* synthetic */ a(int i) {
            this(0, 0, 0, "", "", "", false);
        }
    }

    /* compiled from: PhotoWidgetManagementViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "PhotoWidgetManagementViewModel.diffedViewDataSet";
        }
    }

    /* compiled from: PhotoWidgetManagementViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<Unit> {
        final /* synthetic */ z2h this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(z2h z2h) {
            super(0);
            this.this$0 = z2h;
        }

        /* JADX WARNING: Removed duplicated region for block: B:13:0x0080  */
        /* JADX WARNING: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
        @Override // kotlin.jvm.functions.Function0
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void invoke() {
            /*
                r12 = this;
                com.oplus.aiunit.vision.z2h r0 = r12.this$0
                r0.h()
                com.oplus.aiunit.vision.z2h r12 = r12.this$0
                androidx.lifecycle.MutableLiveData<com.oplus.gallery.foundation.util.collections.ExtraMap> r0 = r12.e
                java.lang.Object r1 = r0.getValue()
                if (r1 == 0) goto L_0x0011
                goto L_0x008d
            L_0x0011:
                com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r1 = r12.c
                com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel r2 = r1.J()
                androidx.lifecycle.MutableLiveData<com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel$DataSource> r2 = r2.f
                java.lang.Object r2 = r2.getValue()
                com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel$DataSource r2 = (com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel.DataSource) r2
                androidx.lifecycle.MutableLiveData<com.oplus.aiunit.vision.z2h$a> r12 = r12.d
                if (r2 == 0) goto L_0x007d
                java.lang.String r2 = r2.b
                if (r2 == 0) goto L_0x007d
                com.oplus.gallery.business_lib.api.IWidgetDM r3 = com.oplus.aiunit.vision.e01.o()
                android.content.Context r1 = r1.getContext()
                com.oplus.aiunit.vision.fue r2 = com.oplus.aiunit.vision.fue.b(r2)
                java.lang.String r4 = "fromString(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r4)
                com.oplus.gallery.foundation.util.collections.ExtraMap r1 = r3.f(r1, r2)
                if (r1 == 0) goto L_0x007d
                r0.postValue(r1)
                com.oplus.aiunit.vision.z2h$a r10 = new com.oplus.aiunit.vision.z2h$a
                r9 = 1
                java.lang.String r2 = "widget_code"
                java.lang.String r3 = ""
                java.lang.String r6 = r1.getString(r2, r3)
                java.lang.String r2 = "widget_mode"
                r4 = 0
                int r5 = r1.getInt(r2, r4)
                java.lang.String r2 = "widget_track_mode_name"
                java.lang.String r7 = r1.getString(r2, r3)
                java.lang.String r2 = "display_list_id"
                java.lang.String r8 = r1.getString(r2, r3)
                java.lang.String r2 = "text_of_remove_from_list_menu"
                int r11 = r1.getInt(r2, r4)
                java.lang.String r2 = "toast_after_all_removed"
                int r1 = r1.getInt(r2, r4)
                r2 = r10
                r3 = r5
                r4 = r11
                r5 = r1
                r2.<init>(r3, r4, r5, r6, r7, r8, r9)
                r12.postValue(r10)
                kotlin.Unit r1 = kotlin.Unit.INSTANCE
                goto L_0x007e
            L_0x007d:
                r1 = 0
            L_0x007e:
                if (r1 != 0) goto L_0x008d
                com.oplus.gallery.foundation.util.collections.ExtraMap r1 = new com.oplus.gallery.foundation.util.collections.ExtraMap
                r1.<init>()
                r0.postValue(r1)
                com.oplus.aiunit.vision.z2h$a r0 = com.oplus.aiunit.vision.z2h.a.h
                r12.postValue(r0)
            L_0x008d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.z2h.c.invoke():void");
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public z2h(PhotoViewModel photoViewModel) {
        super(photoViewModel);
        Intrinsics.checkNotNullParameter(photoViewModel, "pageViewModel");
        this.c = photoViewModel;
    }

    public final void h() {
        a value;
        boolean z;
        PhotoViewModel photoViewModel = this.c;
        Integer value2 = photoViewModel.L().v.getValue();
        if (value2 != null && (value = this.d.getValue()) != null) {
            boolean z2 = false;
            if (value2.intValue() == R$id.action_custom_remove_from_widget_list || value2.intValue() == R$id.action_recommended_remove_from_widget_list) {
                z = true;
            } else {
                z = false;
            }
            if (e7j.j(photoViewModel.H()) == 0) {
                z2 = true;
            }
            if (value.f12820a && z2 && z && !this.f) {
                this.f = true;
                int i = value.g;
                if (i > 0) {
                    String string = photoViewModel.getContext().getString(i);
                    if (!TextUtils.isEmpty(string)) {
                        kim.h(string);
                    }
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.lyg, com.oplus.aiunit.vision.gla
    public final void onCreate() {
        this.c.H().g.observeForever(this.g);
    }

    @Override // com.oplus.aiunit.vision.lyg, com.oplus.aiunit.vision.gla
    public final void onDestroy() {
        this.c.H().g.removeObserver(this.g);
    }

    @Override // com.oplus.aiunit.vision.lyg, com.oplus.aiunit.vision.gla
    public final void onStop() {
        h();
    }
}
