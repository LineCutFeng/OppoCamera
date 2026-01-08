package androidx.media3.session;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.IBinder;
import androidx.annotation.Nullable;
import androidx.core.app.BundleCompat;
import androidx.media3.common.Bundleable;
import androidx.media3.common.Player;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.session.IMediaSession;

/* access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class ConnectionState implements Bundleable {
    public final int libraryVersion;
    public final Player.Commands playerCommandsFromPlayer;
    public final Player.Commands playerCommandsFromSession;
    public final PlayerInfo playerInfo;
    @Nullable
    public final PendingIntent sessionActivity;
    public final IMediaSession sessionBinder;
    public final SessionCommands sessionCommands;
    public final int sessionInterfaceVersion;
    public final Bundle tokenExtras;
    private static final String FIELD_LIBRARY_VERSION = Util.intToStringMaxRadix(0);
    private static final String FIELD_SESSION_BINDER = Util.intToStringMaxRadix(1);
    private static final String FIELD_SESSION_ACTIVITY = Util.intToStringMaxRadix(2);
    private static final String FIELD_SESSION_COMMANDS = Util.intToStringMaxRadix(3);
    private static final String FIELD_PLAYER_COMMANDS_FROM_SESSION = Util.intToStringMaxRadix(4);
    private static final String FIELD_PLAYER_COMMANDS_FROM_PLAYER = Util.intToStringMaxRadix(5);
    private static final String FIELD_TOKEN_EXTRAS = Util.intToStringMaxRadix(6);
    private static final String FIELD_PLAYER_INFO = Util.intToStringMaxRadix(7);
    private static final String FIELD_SESSION_INTERFACE_VERSION = Util.intToStringMaxRadix(8);
    public static final Bundleable.Creator<ConnectionState> CREATOR = new e();

    public ConnectionState(int i, int i2, IMediaSession iMediaSession, @Nullable PendingIntent pendingIntent, SessionCommands sessionCommands, Player.Commands commands, Player.Commands commands2, Bundle bundle, PlayerInfo playerInfo) {
        this.libraryVersion = i;
        this.sessionInterfaceVersion = i2;
        this.sessionBinder = iMediaSession;
        this.sessionCommands = sessionCommands;
        this.playerCommandsFromSession = commands;
        this.playerCommandsFromPlayer = commands2;
        this.sessionActivity = pendingIntent;
        this.tokenExtras = bundle;
        this.playerInfo = playerInfo;
    }

    /* access modifiers changed from: private */
    public static ConnectionState fromBundle(Bundle bundle) {
        SessionCommands sessionCommands;
        Player.Commands commands;
        Player.Commands commands2;
        PlayerInfo playerInfo;
        Bundle bundle2;
        int i = bundle.getInt(FIELD_LIBRARY_VERSION, 0);
        int i2 = bundle.getInt(FIELD_SESSION_INTERFACE_VERSION, 0);
        IBinder iBinder = (IBinder) Assertions.checkNotNull(BundleCompat.getBinder(bundle, FIELD_SESSION_BINDER));
        PendingIntent pendingIntent = (PendingIntent) bundle.getParcelable(FIELD_SESSION_ACTIVITY);
        Bundle bundle3 = bundle.getBundle(FIELD_SESSION_COMMANDS);
        if (bundle3 == null) {
            sessionCommands = SessionCommands.EMPTY;
        } else {
            sessionCommands = SessionCommands.CREATOR.fromBundle(bundle3);
        }
        Bundle bundle4 = bundle.getBundle(FIELD_PLAYER_COMMANDS_FROM_PLAYER);
        if (bundle4 == null) {
            commands = Player.Commands.EMPTY;
        } else {
            commands = Player.Commands.CREATOR.fromBundle(bundle4);
        }
        Bundle bundle5 = bundle.getBundle(FIELD_PLAYER_COMMANDS_FROM_SESSION);
        if (bundle5 == null) {
            commands2 = Player.Commands.EMPTY;
        } else {
            commands2 = Player.Commands.CREATOR.fromBundle(bundle5);
        }
        Bundle bundle6 = bundle.getBundle(FIELD_TOKEN_EXTRAS);
        Bundle bundle7 = bundle.getBundle(FIELD_PLAYER_INFO);
        if (bundle7 == null) {
            playerInfo = PlayerInfo.DEFAULT;
        } else {
            playerInfo = PlayerInfo.CREATOR.fromBundle(bundle7);
        }
        IMediaSession asInterface = IMediaSession.Stub.asInterface(iBinder);
        if (bundle6 == null) {
            bundle2 = Bundle.EMPTY;
        } else {
            bundle2 = bundle6;
        }
        return new ConnectionState(i, i2, asInterface, pendingIntent, sessionCommands, commands2, commands, bundle2, playerInfo);
    }

    @Override // androidx.media3.common.Bundleable
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(FIELD_LIBRARY_VERSION, this.libraryVersion);
        BundleCompat.putBinder(bundle, FIELD_SESSION_BINDER, this.sessionBinder.asBinder());
        bundle.putParcelable(FIELD_SESSION_ACTIVITY, this.sessionActivity);
        bundle.putBundle(FIELD_SESSION_COMMANDS, this.sessionCommands.toBundle());
        bundle.putBundle(FIELD_PLAYER_COMMANDS_FROM_SESSION, this.playerCommandsFromSession.toBundle());
        bundle.putBundle(FIELD_PLAYER_COMMANDS_FROM_PLAYER, this.playerCommandsFromPlayer.toBundle());
        bundle.putBundle(FIELD_TOKEN_EXTRAS, this.tokenExtras);
        bundle.putBundle(FIELD_PLAYER_INFO, this.playerInfo.toBundle(MediaUtils.intersect(this.playerCommandsFromSession, this.playerCommandsFromPlayer), false, false));
        bundle.putInt(FIELD_SESSION_INTERFACE_VERSION, this.sessionInterfaceVersion);
        return bundle;
    }
}
