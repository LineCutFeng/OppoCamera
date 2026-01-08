package com.oplus.gallery.business_lib.util.draganddrop.listener;

import android.app.Activity;
import android.content.ClipData;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.DragEvent;
import android.view.View;
import androidx.annotation.RequiresApi;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.dv5;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.pw5;
import com.oplus.aiunit.vision.qw5;
import com.oplus.aiunit.vision.t0d;
import com.oplus.aiunit.vision.yxh;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DropEventProxy.kt */
@RequiresApi(11)
/* loaded from: classes8.dex */
public final class DropEventProxy implements View.OnDragListener {

    /* renamed from: a  reason: collision with root package name */
    public final a f13720a;

    /* compiled from: DropEventProxy.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/business_lib/util/draganddrop/listener/DropEventProxy$DropSupportType;", "", "(Ljava/lang/String;I)V", "CODE_ALL_SUPPORT", "CODE_ALL_NOT_SUPPORT", "CODE_PART_NOT_SUPPORT", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class DropSupportType extends Enum<DropSupportType> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ DropSupportType[] $VALUES;
        public static final DropSupportType CODE_ALL_SUPPORT = new DropSupportType("CODE_ALL_SUPPORT", 0);
        public static final DropSupportType CODE_ALL_NOT_SUPPORT = new DropSupportType("CODE_ALL_NOT_SUPPORT", 1);
        public static final DropSupportType CODE_PART_NOT_SUPPORT = new DropSupportType("CODE_PART_NOT_SUPPORT", 2);

        private static final /* synthetic */ DropSupportType[] $values() {
            return new DropSupportType[]{CODE_ALL_SUPPORT, CODE_ALL_NOT_SUPPORT, CODE_PART_NOT_SUPPORT};
        }

        static {
            DropSupportType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private DropSupportType(String str, int i) {
        }

        public static EnumEntries<DropSupportType> getEntries() {
            return $ENTRIES;
        }

        public static DropSupportType valueOf(String str) {
            return (DropSupportType) Enum.valueOf(DropSupportType.class, str);
        }

        public static DropSupportType[] values() {
            return (DropSupportType[]) $VALUES.clone();
        }
    }

    public DropEventProxy(a aVar) {
        this.f13720a = aVar;
    }

    @Override // android.view.View.OnDragListener
    public final boolean onDrag(View view, DragEvent dragEvent) {
        Activity activity;
        boolean z;
        Pair pair;
        Activity activity2;
        DropSupportType dropSupportType;
        Intrinsics.checkNotNullParameter(view, "v");
        Intrinsics.checkNotNullParameter(dragEvent, NotificationCompat.CATEGORY_EVENT);
        int action = dragEvent.getAction();
        if (action == 1) {
            return dv5.f3434a;
        }
        if (action == 3) {
            Context context = view.getContext();
            if (context instanceof Activity) {
                activity = (Activity) context;
            } else {
                activity = null;
            }
            if (activity == null || activity.isDestroyed()) {
                z = false;
            } else {
                z = true;
            }
            if (!z || activity.isFinishing()) {
                kg8.K("DropEventProxy", "filterData continue, activity is destroyed", null);
                return false;
            }
            if (dragEvent.getClipDescription() == null) {
                kg8.H("DropEventProxy", 3, pw5.INSTANCE);
                pair = new Pair(DropSupportType.CODE_ALL_NOT_SUPPORT, new ArrayList());
            } else {
                if (!Intrinsics.areEqual("galleryDrag", dragEvent.getClipDescription().getLabel())) {
                    try {
                        Context context2 = view.getContext();
                        if (context2 instanceof Activity) {
                            activity2 = (Activity) context2;
                        } else {
                            activity2 = null;
                        }
                        if (activity2 != null) {
                            activity2.requestDragAndDropPermissions(dragEvent);
                        }
                    } catch (SecurityException e) {
                        kg8.s("DropEventProxy", 3, null, new qw5(e), 4);
                        pair = new Pair(DropSupportType.CODE_ALL_NOT_SUPPORT, new ArrayList());
                    }
                }
                ArrayList arrayList = new ArrayList();
                int itemCount = dragEvent.getClipData().getItemCount();
                for (int i = 0; i < itemCount; i++) {
                    ClipData.Item itemAt = dragEvent.getClipData().getItemAt(i);
                    Context context3 = view.getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    String c = t0d.c(context3, itemAt.getUri());
                    if (!t0d.j(c) && !t0d.n(c)) {
                        kg8.e("DropEventProxy", "filterData not support, uri=" + itemAt.getUri(), null);
                    } else if (c != null) {
                        Uri uri = itemAt.getUri();
                        Intrinsics.checkNotNullExpressionValue(uri, "getUri(...)");
                        if (t0d.p(uri) || !TextUtils.isEmpty(t0d.e(c))) {
                            arrayList.add(new Pair(c, itemAt.getUri()));
                        } else {
                            StringBuilder a2 = yxh.a("filterData not support, mimeType:", c, ",uri=");
                            a2.append(itemAt.getUri());
                            kg8.e("DropEventProxy", a2.toString(), null);
                        }
                    }
                }
                if (dragEvent.getClipData().getItemCount() == arrayList.size() && arrayList.size() != 0) {
                    dropSupportType = DropSupportType.CODE_ALL_SUPPORT;
                } else if (arrayList.size() == 0) {
                    dropSupportType = DropSupportType.CODE_ALL_NOT_SUPPORT;
                } else {
                    dropSupportType = DropSupportType.CODE_PART_NOT_SUPPORT;
                }
                pair = new Pair(dropSupportType, arrayList);
            }
            if (dragEvent.getClipDescription() != null && !Intrinsics.areEqual("galleryDrag", dragEvent.getClipDescription().getLabel())) {
                a aVar = this.f13720a;
                if (aVar == null) {
                    return true;
                }
                aVar.a((DropSupportType) pair.getFirst(), (ArrayList) pair.getSecond());
                return true;
            }
        }
        return false;
    }
}
