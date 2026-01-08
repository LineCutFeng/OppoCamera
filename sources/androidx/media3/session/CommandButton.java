package androidx.media3.session;

import android.os.Bundle;
import androidx.annotation.DrawableRes;
import androidx.annotation.Nullable;
import androidx.media3.common.Bundleable;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.oplus.aiunit.vision.tl4;

/* loaded from: classes.dex */
public final class CommandButton implements Bundleable {
    public final CharSequence displayName;
    @UnstableApi
    public final Bundle extras;
    @DrawableRes
    public final int iconResId;
    public final boolean isEnabled;
    public final int playerCommand;
    @Nullable
    public final SessionCommand sessionCommand;
    private static final String FIELD_SESSION_COMMAND = Util.intToStringMaxRadix(0);
    private static final String FIELD_PLAYER_COMMAND = Util.intToStringMaxRadix(1);
    private static final String FIELD_ICON_RES_ID = Util.intToStringMaxRadix(2);
    private static final String FIELD_DISPLAY_NAME = Util.intToStringMaxRadix(3);
    private static final String FIELD_EXTRAS = Util.intToStringMaxRadix(4);
    private static final String FIELD_ENABLED = Util.intToStringMaxRadix(5);
    @UnstableApi
    public static final Bundleable.Creator<CommandButton> CREATOR = new tl4();

    /* loaded from: classes.dex */
    public static final class Builder {
        private boolean enabled;
        @DrawableRes
        private int iconResId;
        @Nullable
        private SessionCommand sessionCommand;
        private CharSequence displayName = "";
        private Bundle extras = Bundle.EMPTY;
        private int playerCommand = -1;

        public CommandButton build() {
            return new CommandButton(this.sessionCommand, this.playerCommand, this.iconResId, this.displayName, this.extras, this.enabled);
        }

        @CanIgnoreReturnValue
        public Builder setDisplayName(CharSequence charSequence) {
            this.displayName = charSequence;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setEnabled(boolean z) {
            this.enabled = z;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setExtras(Bundle bundle) {
            this.extras = new Bundle(bundle);
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setIconResId(@DrawableRes int i) {
            this.iconResId = i;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setPlayerCommand(int i) {
            boolean z;
            if (this.sessionCommand == null) {
                z = true;
            } else {
                z = false;
            }
            Assertions.checkArgument(z, "sessionCommand is already set. Only one of sessionCommand and playerCommand should be set.");
            this.playerCommand = i;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setSessionCommand(SessionCommand sessionCommand) {
            boolean z;
            Assertions.checkNotNull(sessionCommand, "sessionCommand should not be null.");
            if (this.playerCommand == -1) {
                z = true;
            } else {
                z = false;
            }
            Assertions.checkArgument(z, "playerCommands is already set. Only one of sessionCommand and playerCommand should be set.");
            this.sessionCommand = sessionCommand;
            return this;
        }
    }

    /* access modifiers changed from: private */
    public static CommandButton fromBundle(Bundle bundle) {
        SessionCommand sessionCommand;
        Bundle bundle2 = bundle.getBundle(FIELD_SESSION_COMMAND);
        if (bundle2 == null) {
            sessionCommand = null;
        } else {
            sessionCommand = SessionCommand.CREATOR.fromBundle(bundle2);
        }
        int i = bundle.getInt(FIELD_PLAYER_COMMAND, -1);
        int i2 = bundle.getInt(FIELD_ICON_RES_ID, 0);
        CharSequence charSequence = bundle.getCharSequence(FIELD_DISPLAY_NAME, "");
        Bundle bundle3 = bundle.getBundle(FIELD_EXTRAS);
        boolean z = bundle.getBoolean(FIELD_ENABLED, false);
        Builder builder = new Builder();
        if (sessionCommand != null) {
            builder.setSessionCommand(sessionCommand);
        }
        if (i != -1) {
            builder.setPlayerCommand(i);
        }
        Builder displayName = builder.setIconResId(i2).setDisplayName(charSequence);
        if (bundle3 == null) {
            bundle3 = Bundle.EMPTY;
        }
        return displayName.setExtras(bundle3).setEnabled(z).build();
    }

    @Override // androidx.media3.common.Bundleable
    @UnstableApi
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        SessionCommand sessionCommand = this.sessionCommand;
        if (sessionCommand != null) {
            bundle.putBundle(FIELD_SESSION_COMMAND, sessionCommand.toBundle());
        }
        bundle.putInt(FIELD_PLAYER_COMMAND, this.playerCommand);
        bundle.putInt(FIELD_ICON_RES_ID, this.iconResId);
        bundle.putCharSequence(FIELD_DISPLAY_NAME, this.displayName);
        bundle.putBundle(FIELD_EXTRAS, this.extras);
        bundle.putBoolean(FIELD_ENABLED, this.isEnabled);
        return bundle;
    }

    private CommandButton(@Nullable SessionCommand sessionCommand, int i, @DrawableRes int i2, CharSequence charSequence, Bundle bundle, boolean z) {
        this.sessionCommand = sessionCommand;
        this.playerCommand = i;
        this.iconResId = i2;
        this.displayName = charSequence;
        this.extras = new Bundle(bundle);
        this.isEnabled = z;
    }
}
