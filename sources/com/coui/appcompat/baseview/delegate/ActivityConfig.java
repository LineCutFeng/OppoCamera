package com.coui.appcompat.baseview.delegate;

import kotlin.Metadata;

/* compiled from: ActivityConfig.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\bf\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0004R\u0012\u0010\u0005\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004R\u0012\u0010\u0007\u001a\u00020\bX¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/coui/appcompat/baseview/delegate/ActivityConfig;", "", "isHomeAsUpEnabled", "", "()Z", "needFoldObserver", "getNeedFoldObserver", "statusType", "", "getStatusType", "()I", "Companion", "coui-support-component_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface ActivityConfig {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final int STATUS_IMMERSE = 0;
    public static final int STATUS_TRANSLUCENT = 1;

    /* compiled from: ActivityConfig.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/coui/appcompat/baseview/delegate/ActivityConfig$Companion;", "", "()V", "STATUS_IMMERSE", "", "STATUS_TRANSLUCENT", "coui-support-component_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int STATUS_IMMERSE = 0;
        public static final int STATUS_TRANSLUCENT = 1;

        private Companion() {
        }
    }

    boolean getNeedFoldObserver();

    int getStatusType();

    boolean isHomeAsUpEnabled();
}
