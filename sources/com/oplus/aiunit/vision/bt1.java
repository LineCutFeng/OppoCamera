package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.net.Uri;
import com.oplus.aiunit.vision.gfi;
import com.oplus.gallery.business_lib.seniorpicked.PageState;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BasePickedAlbum.kt */
/* loaded from: classes8.dex */
public class bt1 extends abm {
    public static final Uri[] Q = {jt8.b, Uri.parse("content://com.oplus.gallery.database.provider.gallery/senior_media"), j45.c};
    public String H;
    public String O = "";
    public String P = "";

    /* compiled from: BasePickedAlbum.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f2509a;

        static {
            int[] iArr = new int[PageState.values().length];
            try {
                iArr[PageState.STATE_ALL_MEDIA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PageState.STATE_PICKED_MEDIA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f2509a = iArr;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bt1(Context context, fue fue) {
        super(context, z1n.d(3, fue));
        Intrinsics.checkNotNullParameter(fue, "path");
        Intrinsics.checkNotNullParameter(context, "application");
        fue.j(this);
        this.b = fue;
        Z(N0());
    }

    public static int L0(Cursor cursor, PageState pageState) {
        int i = a.f2509a[pageState.ordinal()];
        if (i == 1) {
            return cursor.getInt(3);
        }
        if (i == 2) {
            return cursor.getInt(3) - cursor.getInt(2);
        }
        throw new NoWhenBranchMatchedException();
    }

    public static PageState M0() {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        PageState pageState = PageState.STATE_ALL_MEDIA;
        if (r8j.d(context, null, "key_picked_media_state", pageState.getValue()) == pageState.getValue()) {
            return pageState;
        }
        return PageState.STATE_PICKED_MEDIA;
    }

    public static List O0(StringBuilder sb, PageState pageState) {
        boolean z;
        Intrinsics.checkNotNullParameter(sb, "fromTableWhere");
        Intrinsics.checkNotNullParameter(pageState, "pageState");
        try {
            gfi.a aVar = new gfi.a();
            aVar.f6623a = 0;
            aVar.b = 20;
            aVar.h = new e93();
            aVar.f = " SELECT media_type,count(DISTINCT similar_group_id),count(similar_group_id),count(*)" + ((CharSequence) sb) + " GROUP BY media_type";
            aVar.g = null;
            Closeable closeable = (Closeable) new gfi(aVar).a();
            Cursor cursor = (Cursor) closeable;
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            while (true) {
                if (cursor == null || !cursor.moveToNext()) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    int i5 = cursor.getInt(0);
                    if (i5 == 1) {
                        Intrinsics.checkNotNull(cursor);
                        int i6 = a.f2509a[pageState.ordinal()];
                        if (i6 == 1) {
                            i = 0;
                        } else if (i6 == 2) {
                            i = cursor.getInt(1);
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                        i2 = L0(cursor, pageState);
                    } else if (i5 == 3) {
                        Intrinsics.checkNotNull(cursor);
                        int i7 = a.f2509a[pageState.ordinal()];
                        if (i7 == 1) {
                            i3 = 0;
                        } else if (i7 == 2) {
                            i3 = cursor.getInt(1);
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                        i4 = L0(cursor, pageState);
                    }
                } else {
                    List mutableListOf = CollectionsKt.mutableListOf(CollectionsKt.mutableListOf(Integer.valueOf(i), Integer.valueOf(i2)), CollectionsKt.mutableListOf(Integer.valueOf(i3), Integer.valueOf(i4)));
                    CloseableKt.closeFinally(closeable, null);
                    return mutableListOf;
                }
            }
        } catch (SQLException e) {
            kg8.o("BasePickedAlbum", "querySpecifiedCount " + e, null);
            return new ArrayList();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0056, code lost:
        if (r9 < ((java.lang.Number) com.oplus.aiunit.vision.j6h.m.getValue()).intValue()) goto L_0x005c;
     */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0062  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0065  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean P0(int r8, int r9) {
        /*
            kotlin.Lazy r0 = com.oplus.aiunit.vision.rfm.h
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            java.lang.String r1 = "key_picked_media_state"
            java.lang.String r2 = "context"
            r3 = 0
            r4 = 0
            if (r0 == 0) goto L_0x0027
            android.content.Context r8 = com.oplus.aiunit.vision.zt4.f13129a
            if (r8 == 0) goto L_0x0019
            goto L_0x001d
        L_0x0019:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
            r8 = r3
        L_0x001d:
            com.oplus.gallery.business_lib.seniorpicked.PageState r9 = com.oplus.gallery.business_lib.seniorpicked.PageState.STATE_ALL_MEDIA
            int r9 = r9.getValue()
            com.oplus.aiunit.vision.r8j.j(r8, r3, r1, r9)
            return r4
        L_0x0027:
            com.oplus.gallery.business_lib.seniorpicked.PageState r0 = M0()
            java.lang.String r5 = "updatePageState, total:"
            java.lang.String r6 = ", image:"
            java.lang.String r7 = ", pageStateInSP:"
            java.lang.StringBuilder r5 = com.oplus.aiunit.vision.bl2.a(r5, r8, r6, r9, r7)
            r5.append(r0)
            java.lang.String r5 = r5.toString()
            java.lang.String r6 = "BasePickedAlbum"
            com.oplus.aiunit.vision.kg8.e(r6, r5, r3)
            if (r8 <= 0) goto L_0x005c
            com.oplus.gallery.business_lib.seniorpicked.PageState r8 = com.oplus.gallery.business_lib.seniorpicked.PageState.STATE_ALL_MEDIA
            if (r0 != r8) goto L_0x0059
            java.lang.String[] r8 = com.oplus.aiunit.vision.j6h.f5778a
            kotlin.Lazy r8 = com.oplus.aiunit.vision.j6h.m
            java.lang.Object r8 = r8.getValue()
            java.lang.Number r8 = (java.lang.Number) r8
            int r8 = r8.intValue()
            if (r9 >= r8) goto L_0x0059
            goto L_0x005c
        L_0x0059:
            com.oplus.gallery.business_lib.seniorpicked.PageState r8 = com.oplus.gallery.business_lib.seniorpicked.PageState.STATE_PICKED_MEDIA
            goto L_0x005e
        L_0x005c:
            com.oplus.gallery.business_lib.seniorpicked.PageState r8 = com.oplus.gallery.business_lib.seniorpicked.PageState.STATE_ALL_MEDIA
        L_0x005e:
            com.oplus.gallery.business_lib.seniorpicked.PageState r9 = com.oplus.gallery.business_lib.seniorpicked.PageState.STATE_ALL_MEDIA
            if (r8 != r9) goto L_0x0063
            r4 = 1
        L_0x0063:
            if (r8 == r0) goto L_0x008f
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r5 = "updatePageState -> from "
            r9.<init>(r5)
            r9.append(r0)
            java.lang.String r0 = " to "
            r9.append(r0)
            r9.append(r8)
            java.lang.String r9 = r9.toString()
            com.oplus.aiunit.vision.kg8.e(r6, r9, r3)
            android.content.Context r9 = com.oplus.aiunit.vision.zt4.f13129a
            if (r9 == 0) goto L_0x0084
            goto L_0x0088
        L_0x0084:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
            r9 = r3
        L_0x0088:
            int r8 = r8.getValue()
            com.oplus.aiunit.vision.r8j.j(r9, r3, r1, r8)
        L_0x008f:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.bt1.P0(int, int):boolean");
    }

    @Override // com.oplus.aiunit.vision.shc
    public final void D0(String str) {
        if (!Intrinsics.areEqual(this.h, str)) {
            this.v = true;
        }
        super.D0(str);
    }

    @Override // com.oplus.aiunit.vision.abm, com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc
    public final String H() {
        return this.h;
    }

    public final StringBuilder J0(PageState pageState) {
        Intrinsics.checkNotNullParameter(pageState, "pageState");
        StringBuilder sb = new StringBuilder();
        if (pageState == PageState.STATE_ALL_MEDIA) {
            StringBuilder sb2 = new StringBuilder(" FROM local_media LEFT JOIN senior_media ON ");
            sb2.append((CharSequence) vxb.i());
            sb2.append(" = ");
            sb2.append((CharSequence) vxb.e());
            sb.append((CharSequence) sb2);
            sb.append(" WHERE (invalid IN (0,4)) AND ");
            sb.append(m65.q("local_media"));
            sb.append(" AND ");
            sb.append(R());
        } else {
            if (this.H == null) {
                this.H = y4h.b().toString();
                Unit unit = Unit.INSTANCE;
            }
            sb.append(this.H);
        }
        return sb;
    }

    public Uri[] N0() {
        return Q;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final String u(boolean z) {
        nl.f("getDefaultOrder ", z, "BasePickedAlbum", null);
        if (z) {
            return this.O;
        }
        return this.P;
    }

    @Override // com.oplus.aiunit.vision.abm, com.oplus.aiunit.vision.shc
    public void x0() {
        this.D = null;
        this.H = null;
    }
}
