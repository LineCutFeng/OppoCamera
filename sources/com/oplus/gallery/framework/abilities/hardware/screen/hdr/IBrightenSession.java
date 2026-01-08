package com.oplus.gallery.framework.abilities.hardware.screen.hdr;

import android.graphics.Bitmap;
import android.view.AttachedSurfaceControl;
import android.view.SurfaceControl;
import androidx.annotation.MainThread;
import androidx.annotation.WorkerThread;
import com.oplus.aiunit.vision.px6;
import com.oplus.aiunit.vision.ux6;
import com.oplus.aiunit.vision.v4a;
import com.oplus.aiunit.vision.v9c;
import com.oplus.gallery.framework.abilities.hardware.IScreen;
import com.oplus.gallery.standard_lib.codec.drawable.IHdrMetadataPack;
import java.io.Closeable;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: IBrightenSession.kt */
/* loaded from: classes9.dex */
public interface IBrightenSession extends Closeable {

    /* compiled from: IBrightenSession.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/framework/abilities/hardware/screen/hdr/IBrightenSession$BacklightMode;", "", "(Ljava/lang/String;I)V", "CLOSE_CAMERA_DOLBY", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public static final class BacklightMode extends Enum<BacklightMode> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ BacklightMode[] $VALUES;
        public static final BacklightMode CLOSE_CAMERA_DOLBY = new BacklightMode("CLOSE_CAMERA_DOLBY", 0);

        private static final /* synthetic */ BacklightMode[] $values() {
            return new BacklightMode[]{CLOSE_CAMERA_DOLBY};
        }

        static {
            BacklightMode[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private BacklightMode(String str, int i) {
            super(str, i);
        }

        public static EnumEntries<BacklightMode> getEntries() {
            return $ENTRIES;
        }

        public static BacklightMode valueOf(String str) {
            return (BacklightMode) Enum.valueOf(BacklightMode.class, str);
        }

        public static BacklightMode[] values() {
            return (BacklightMode[]) $VALUES.clone();
        }
    }

    /* compiled from: IBrightenSession.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/oplus/gallery/framework/abilities/hardware/screen/hdr/IBrightenSession$ChannelState;", "", "(Ljava/lang/String;I)V", "INITIAL", "PRE_ACTIVE", "THUMBNAIL", "ACTIVE", "RECYCLING", "INVALIDATING", "CLOSING", "RESET", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public static final class ChannelState extends Enum<ChannelState> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ChannelState[] $VALUES;
        public static final ChannelState INITIAL = new ChannelState("INITIAL", 0);
        public static final ChannelState PRE_ACTIVE = new ChannelState("PRE_ACTIVE", 1);
        public static final ChannelState THUMBNAIL = new ChannelState("THUMBNAIL", 2);
        public static final ChannelState ACTIVE = new ChannelState("ACTIVE", 3);
        public static final ChannelState RECYCLING = new ChannelState("RECYCLING", 4);
        public static final ChannelState INVALIDATING = new ChannelState("INVALIDATING", 5);
        public static final ChannelState CLOSING = new ChannelState("CLOSING", 6);
        public static final ChannelState RESET = new ChannelState("RESET", 7);

        private static final /* synthetic */ ChannelState[] $values() {
            return new ChannelState[]{INITIAL, PRE_ACTIVE, THUMBNAIL, ACTIVE, RECYCLING, INVALIDATING, CLOSING, RESET};
        }

        static {
            ChannelState[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private ChannelState(String str, int i) {
            super(str, i);
        }

        public static EnumEntries<ChannelState> getEntries() {
            return $ENTRIES;
        }

        public static ChannelState valueOf(String str) {
            return (ChannelState) Enum.valueOf(ChannelState.class, str);
        }

        public static ChannelState[] values() {
            return (ChannelState[]) $VALUES.clone();
        }
    }

    /* compiled from: IBrightenSession.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0010\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/oplus/gallery/framework/abilities/hardware/screen/hdr/IBrightenSession$SessionEvent;", "", "(Ljava/lang/String;I)V", "START_PRESENTED", "STOP_PRESENTED", "PHOTO_RECYCLING", "PHOTO_INVALIDATE", "PHOTO_FOCUS_CHANGED", "DISABLE_HDR_IMAGE", "DISABLE_DOLBY_VISION", "RELEASE", "CREATE", "DISABLE_HDR_IMAGE_SURFACE", "ENTER_EDIT_PAGE", "EXIT_EDIT_PAGE", "FORCE_RENDERING_BY_GPU", "RESTORE_DEFAULT_RENDERING_TYPE", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public static final class SessionEvent extends Enum<SessionEvent> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ SessionEvent[] $VALUES;
        public static final SessionEvent START_PRESENTED = new SessionEvent("START_PRESENTED", 0);
        public static final SessionEvent STOP_PRESENTED = new SessionEvent("STOP_PRESENTED", 1);
        public static final SessionEvent PHOTO_RECYCLING = new SessionEvent("PHOTO_RECYCLING", 2);
        public static final SessionEvent PHOTO_INVALIDATE = new SessionEvent("PHOTO_INVALIDATE", 3);
        public static final SessionEvent PHOTO_FOCUS_CHANGED = new SessionEvent("PHOTO_FOCUS_CHANGED", 4);
        public static final SessionEvent DISABLE_HDR_IMAGE = new SessionEvent("DISABLE_HDR_IMAGE", 5);
        public static final SessionEvent DISABLE_DOLBY_VISION = new SessionEvent("DISABLE_DOLBY_VISION", 6);
        public static final SessionEvent RELEASE = new SessionEvent("RELEASE", 7);
        public static final SessionEvent CREATE = new SessionEvent("CREATE", 8);
        public static final SessionEvent DISABLE_HDR_IMAGE_SURFACE = new SessionEvent("DISABLE_HDR_IMAGE_SURFACE", 9);
        public static final SessionEvent ENTER_EDIT_PAGE = new SessionEvent("ENTER_EDIT_PAGE", 10);
        public static final SessionEvent EXIT_EDIT_PAGE = new SessionEvent("EXIT_EDIT_PAGE", 11);
        public static final SessionEvent FORCE_RENDERING_BY_GPU = new SessionEvent("FORCE_RENDERING_BY_GPU", 12);
        public static final SessionEvent RESTORE_DEFAULT_RENDERING_TYPE = new SessionEvent("RESTORE_DEFAULT_RENDERING_TYPE", 13);

        private static final /* synthetic */ SessionEvent[] $values() {
            return new SessionEvent[]{START_PRESENTED, STOP_PRESENTED, PHOTO_RECYCLING, PHOTO_INVALIDATE, PHOTO_FOCUS_CHANGED, DISABLE_HDR_IMAGE, DISABLE_DOLBY_VISION, RELEASE, CREATE, DISABLE_HDR_IMAGE_SURFACE, ENTER_EDIT_PAGE, EXIT_EDIT_PAGE, FORCE_RENDERING_BY_GPU, RESTORE_DEFAULT_RENDERING_TYPE};
        }

        static {
            SessionEvent[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private SessionEvent(String str, int i) {
            super(str, i);
        }

        public static EnumEntries<SessionEvent> getEntries() {
            return $ENTRIES;
        }

        public static SessionEvent valueOf(String str) {
            return (SessionEvent) Enum.valueOf(SessionEvent.class, str);
        }

        public static SessionEvent[] values() {
            return (SessionEvent[]) $VALUES.clone();
        }
    }

    /* compiled from: IBrightenSession.kt */
    /* loaded from: classes9.dex */
    public static final class a {
        public static /* synthetic */ boolean a(IBrightenSession iBrightenSession, ux6 ux6, px6.b bVar, int i) {
            px6.e eVar = bVar;
            if ((i & 4) != 0) {
                eVar = px6.e.f8731a;
            }
            return iBrightenSession.Z3(ux6, null, eVar);
        }

        public static /* synthetic */ boolean b(IBrightenSession iBrightenSession, Bitmap bitmap, px6 px6, int i) {
            SurfaceControl.Transaction transaction;
            if ((i & 1) != 0) {
                transaction = iBrightenSession.E0();
            } else {
                transaction = null;
            }
            if ((i & 4) != 0) {
                px6 = px6.c.f8729a;
            }
            return iBrightenSession.O7(transaction, bitmap, px6);
        }

        public static /* synthetic */ boolean c(IBrightenSession iBrightenSession, IHdrMetadataPack iHdrMetadataPack, px6 px6, int i) {
            SurfaceControl.Transaction transaction;
            if ((i & 1) != 0) {
                transaction = iBrightenSession.E0();
            } else {
                transaction = null;
            }
            if ((i & 4) != 0) {
                px6 = px6.c.f8729a;
            }
            return iBrightenSession.H3(transaction, iHdrMetadataPack, px6);
        }
    }

    void D3(SessionEvent sessionEvent);

    SurfaceControl.Transaction E0();

    void F1(AttachedSurfaceControl attachedSurfaceControl);

    @MainThread
    boolean H3(SurfaceControl.Transaction transaction, IHdrMetadataPack iHdrMetadataPack, px6 px6);

    @MainThread
    void K2(EdrFlags edrFlags);

    @MainThread
    boolean O7(SurfaceControl.Transaction transaction, Bitmap bitmap, px6 px6);

    ChannelState U2();

    void Y6(SurfaceControl surfaceControl, v4a v4a);

    @MainThread
    boolean Z();

    @MainThread
    boolean Z3(ux6 ux6, SurfaceControl.Transaction transaction, px6 px6);

    @WorkerThread
    boolean a5(IHdrMetadataPack iHdrMetadataPack);

    IScreen.BrightenScene i();

    void reset();

    @MainThread
    boolean s1(SurfaceControl.Transaction transaction, v9c v9c, px6 px6);

    boolean x8(BacklightMode backlightMode);
}
