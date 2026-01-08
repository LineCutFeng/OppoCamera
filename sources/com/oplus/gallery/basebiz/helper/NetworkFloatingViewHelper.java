package com.oplus.gallery.basebiz.helper;

import android.content.ContentResolver;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.vid;
import com.oplus.aiunit.vision.yke;
import com.oplus.gallery.basebiz.helper.NetworkFloatingViewHelper;
import com.oplus.gallery.basebiz.permission.helper.CTAHelper;
import com.oplus.gallery.basebiz.widget.FloatingTipsView;
import com.oplus.gallery.framework.abilities.authorizing.R$string;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NetworkFloatingViewHelper.kt */
/* loaded from: classes8.dex */
public final class NetworkFloatingViewHelper {

    /* renamed from: a  reason: collision with root package name */
    public static Boolean f13452a;

    /* compiled from: NetworkFloatingViewHelper.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/basebiz/helper/NetworkFloatingViewHelper$ClickType;", "", "(Ljava/lang/String;I)V", "CLICKED_CLOSE_IMG", "CLICKED_OPEN_NETWORK_TEXT", "basebiz_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class ClickType extends Enum<ClickType> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ClickType[] $VALUES;
        public static final ClickType CLICKED_CLOSE_IMG = new ClickType("CLICKED_CLOSE_IMG", 0);
        public static final ClickType CLICKED_OPEN_NETWORK_TEXT = new ClickType("CLICKED_OPEN_NETWORK_TEXT", 1);

        private static final /* synthetic */ ClickType[] $values() {
            return new ClickType[]{CLICKED_CLOSE_IMG, CLICKED_OPEN_NETWORK_TEXT};
        }

        static {
            ClickType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private ClickType(String str, int i) {
        }

        public static EnumEntries<ClickType> getEntries() {
            return $ENTRIES;
        }

        public static ClickType valueOf(String str) {
            return (ClickType) Enum.valueOf(ClickType.class, str);
        }

        public static ClickType[] values() {
            return (ClickType[]) $VALUES.clone();
        }
    }

    /* compiled from: NetworkFloatingViewHelper.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/basebiz/helper/NetworkFloatingViewHelper$TipsType;", "", "(Ljava/lang/String;I)V", "TIME_LINE", "MEMORIES", "LOCATION", "PERSON", "LABEL", "basebiz_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class TipsType extends Enum<TipsType> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ TipsType[] $VALUES;
        public static final TipsType TIME_LINE = new TipsType("TIME_LINE", 0);
        public static final TipsType MEMORIES = new TipsType("MEMORIES", 1);
        public static final TipsType LOCATION = new TipsType("LOCATION", 2);
        public static final TipsType PERSON = new TipsType("PERSON", 3);
        public static final TipsType LABEL = new TipsType("LABEL", 4);

        private static final /* synthetic */ TipsType[] $values() {
            return new TipsType[]{TIME_LINE, MEMORIES, LOCATION, PERSON, LABEL};
        }

        static {
            TipsType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private TipsType(String str, int i) {
        }

        public static EnumEntries<TipsType> getEntries() {
            return $ENTRIES;
        }

        public static TipsType valueOf(String str) {
            return (TipsType) Enum.valueOf(TipsType.class, str);
        }

        public static TipsType[] values() {
            return (TipsType[]) $VALUES.clone();
        }
    }

    /* compiled from: NetworkFloatingViewHelper.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f13453a;

        static {
            int[] iArr = new int[TipsType.values().length];
            try {
                iArr[TipsType.TIME_LINE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TipsType.PERSON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TipsType.MEMORIES.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TipsType.LABEL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[TipsType.LOCATION.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f13453a = iArr;
        }
    }

    public static FloatingTipsView a(TipsType tipsType, Context context, Function1 function1) {
        int i;
        Intrinsics.checkNotNullParameter(tipsType, "type");
        Intrinsics.checkNotNullParameter(context, "context");
        FloatingTipsView floatingTipsView = new FloatingTipsView(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(tipsType, "type");
        if (!vid.d()) {
            int i2 = a.f13453a[tipsType.ordinal()];
            if (i2 == 1) {
                i = R$string.authorizing_request_network_location_resolve;
            } else if (i2 == 2) {
                i = R$string.authorizing_request_network_person;
            } else if (i2 == 3) {
                i = R$string.authorizing_request_network_memory;
            } else if (i2 != 4) {
                kg8.K("NetworkFloatingViewHelper", "getTipsTextByCase: can't recognize type!", null);
            } else {
                i = R$string.authorizing_request_network_label;
            }
            String string = context.getString(i);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            floatingTipsView.setTipsText(string);
            floatingTipsView.setNegativeButton(floatingTipsView.getContext().getString(R$string.authorizing_option_refuse));
            floatingTipsView.setNegativeButtonListener(new yke(1, tipsType, function1));
            floatingTipsView.setPositiveButton(floatingTipsView.getContext().getString(R$string.authorizing_option_allow));
            floatingTipsView.setPositiveButtonListener(new View.OnClickListener(function1) { // from class: com.oplus.aiunit.vision.lid
                public final /* synthetic */ Function1 b;

                {
                    this.b = r2;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Intrinsics.checkNotNullParameter(NetworkFloatingViewHelper.TipsType.this, "$type");
                    if (!vid.d()) {
                        vid.h(true);
                    }
                    Context context2 = zt4.f13129a;
                    Context context3 = null;
                    if (context2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                        context2 = null;
                    }
                    ContentResolver contentResolver = context2.getContentResolver();
                    Handler handler = CTAHelper.f13463a;
                    contentResolver.notifyChange(hh2.b(), null);
                    Context context4 = zt4.f13129a;
                    if (context4 != null) {
                        context3 = context4;
                    } else {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                    }
                    hw8.d(context3);
                    NetworkFloatingViewHelper.TipsType tipsType2 = NetworkFloatingViewHelper.TipsType.TIME_LINE;
                    Function1 function12 = this.b;
                    if (function12 != null) {
                        function12.invoke(NetworkFloatingViewHelper.ClickType.CLICKED_OPEN_NETWORK_TEXT);
                    }
                }
            });
            return floatingTipsView;
        }
        i = R$string.authorizing_request_network_location_album;
        String string = context.getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        floatingTipsView.setTipsText(string);
        floatingTipsView.setNegativeButton(floatingTipsView.getContext().getString(R$string.authorizing_option_refuse));
        floatingTipsView.setNegativeButtonListener(new yke(1, tipsType, function1));
        floatingTipsView.setPositiveButton(floatingTipsView.getContext().getString(R$string.authorizing_option_allow));
        floatingTipsView.setPositiveButtonListener(new View.OnClickListener(function1) { // from class: com.oplus.aiunit.vision.lid
            public final /* synthetic */ Function1 b;

            {
                this.b = r2;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Intrinsics.checkNotNullParameter(NetworkFloatingViewHelper.TipsType.this, "$type");
                if (!vid.d()) {
                    vid.h(true);
                }
                Context context2 = zt4.f13129a;
                Context context3 = null;
                if (context2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context2 = null;
                }
                ContentResolver contentResolver = context2.getContentResolver();
                Handler handler = CTAHelper.f13463a;
                contentResolver.notifyChange(hh2.b(), null);
                Context context4 = zt4.f13129a;
                if (context4 != null) {
                    context3 = context4;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                }
                hw8.d(context3);
                NetworkFloatingViewHelper.TipsType tipsType2 = NetworkFloatingViewHelper.TipsType.TIME_LINE;
                Function1 function12 = this.b;
                if (function12 != null) {
                    function12.invoke(NetworkFloatingViewHelper.ClickType.CLICKED_OPEN_NETWORK_TEXT);
                }
            }
        });
        return floatingTipsView;
    }
}
