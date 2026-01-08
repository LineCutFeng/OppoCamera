package com.oplus.aiunit.toolkits.callback;

import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\bf\u0018\u0000 \t2\u00020\u0001:\u0001\tJ\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0005H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0005H&¨\u0006\n"}, d2 = {"Lcom/oplus/aiunit/toolkits/callback/SettingsCallback;", "", "onError", "", "code", "", "onSwitch", "status", "onUI", "Companion", "aiunit.sdk.toolkits_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public interface SettingsCallback {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final int SWITCH_CLOSE = 0;
    public static final int SWITCH_DEFAULT = -1;
    public static final int SWITCH_OPEN = 1;
    public static final int UI_DISMISS = 0;
    public static final int UI_NONE = -1;
    public static final int UI_RESUME = 1;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/oplus/aiunit/toolkits/callback/SettingsCallback$Companion;", "", "()V", "SWITCH_CLOSE", "", "SWITCH_DEFAULT", "SWITCH_OPEN", "UI_DISMISS", "UI_NONE", "UI_RESUME", "aiunit.sdk.toolkits_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes7.dex */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int SWITCH_CLOSE = 0;
        public static final int SWITCH_DEFAULT = -1;
        public static final int SWITCH_OPEN = 1;
        public static final int UI_DISMISS = 0;
        public static final int UI_NONE = -1;
        public static final int UI_RESUME = 1;

        private Companion() {
        }
    }

    void onError(int i);

    void onSwitch(int i);

    void onUI(int i);
}
