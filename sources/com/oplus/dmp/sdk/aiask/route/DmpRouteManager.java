package com.oplus.dmp.sdk.aiask.route;

import android.content.Intent;
import androidx.core.os.BundleKt;
import com.oplus.dmp.sdk.GlobalContext;
import com.oplus.dmp.sdk.aiask.data.CalendarReference;
import com.oplus.dmp.sdk.aiask.data.FileReference;
import com.oplus.dmp.sdk.aiask.data.GalleryReference;
import com.oplus.dmp.sdk.aiask.data.MemoryReference;
import com.oplus.dmp.sdk.aiask.data.NoteReference;
import com.oplus.dmp.sdk.aiask.data.QueryScope;
import com.oplus.dmp.sdk.aiask.data.Reference;
import com.oplus.dmp.sdk.aiask.data.SettingsReference;
import com.oplus.dmp.sdk.aiask.data.ThirdFileReference;
import com.oplus.dmp.sdk.aiask.data.TodoReference;
import com.oplus.dmp.sdk.common.log.Logger;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: DmpRouteManager.kt */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J(\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u00042\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020.H\u0002JH\u0010/\u001a\u00020(2\u0006\u0010)\u001a\u00020\u00042\u0006\u00100\u001a\u00020\u00042\u0006\u00101\u001a\u0002022\u0016\u00103\u001a\u0012\u0012\u0004\u0012\u00020\u000404j\b\u0012\u0004\u0012\u00020\u0004`52\u0006\u00106\u001a\u0002022\u0006\u0010-\u001a\u00020.H\u0002J.\u00107\u001a\u00020(2\u0006\u00108\u001a\u00020\u00042\u0006\u00109\u001a\u00020\u00042\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00040;2\u0006\u0010-\u001a\u00020.H\u0002J \u0010<\u001a\u00020(2\u0006\u00101\u001a\u0002022\u0006\u0010=\u001a\u00020\u00042\u0006\u0010-\u001a\u00020.H\u0002JF\u0010>\u001a\u00020(2\u0006\u0010?\u001a\u00020\u00042\u0006\u00101\u001a\u0002022\u0016\u00103\u001a\u0012\u0012\u0004\u0012\u00020\u000404j\b\u0012\u0004\u0012\u00020\u0004`52\f\u0010@\u001a\b\u0012\u0004\u0012\u0002020;2\u0006\u0010-\u001a\u00020.H\u0002J\u001a\u0010A\u001a\u00020(2\b\u0010B\u001a\u0004\u0018\u00010C2\u0006\u0010-\u001a\u00020.H\u0002J(\u0010D\u001a\u00020(2\u0006\u00100\u001a\u00020\u00042\u0006\u00101\u001a\u0002022\u0006\u00106\u001a\u0002022\u0006\u0010-\u001a\u00020.H\u0002J \u0010E\u001a\u00020(2\u0006\u0010F\u001a\u00020\u00042\u0006\u0010G\u001a\u00020\u00042\u0006\u0010-\u001a\u00020.H\u0002J\u0018\u0010H\u001a\u00020(2\u0006\u0010?\u001a\u00020\u00042\u0006\u0010-\u001a\u00020.H\u0002J\u001a\u0010I\u001a\u00020(2\u0006\u0010J\u001a\u00020K2\b\b\u0002\u0010-\u001a\u00020.H\u0007J\u001a\u0010L\u001a\u00020(2\u0006\u0010J\u001a\u00020K2\b\b\u0002\u0010-\u001a\u00020.H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u001b\u0010!\u001a\u00020\"8BX\u0002¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b#\u0010$¨\u0006M"}, d2 = {"Lcom/oplus/dmp/sdk/aiask/route/DmpRouteManager;", "", "()V", "ARG_METHOD", "", "ARG_PATH", "ARG_URI", "BEGIN_TIME", DmpRouteManager.CALENDAR_EVENT, "END_TIME", DmpRouteManager.FILE, DmpRouteManager.GALLERY, "KEY_CHUNK_ID", "KEY_CUR_MEDIA_ID", "KEY_DOC_ID", "KEY_FILE_NAME", "KEY_HIGHLIGHT_CHUNK_ID", "KEY_HIGHLIGHT_WORDS", "KEY_LOCAL_ID", "KEY_MEDIA_FROM", "KEY_MEMORY_ID", "KEY_ORDER_MEDIA_ID_LIST", "KEY_PKG", "KEY_SETTINGS_INTENT", "KEY_WINDOWING_MODE", DmpRouteManager.MEMORY, DmpRouteManager.NOTE, DmpRouteManager.ROUTE_TYPE, DmpRouteManager.SETTINGS, "SHARE", "TAG", DmpRouteManager.THIRD_APP_FILE, DmpRouteManager.TODO, "searchResultRouteManager", "Lcom/oplus/dmp/sdk/aiask/route/SearchResultRouteManager;", "getSearchResultRouteManager", "()Lcom/oplus/dmp/sdk/aiask/route/SearchResultRouteManager;", "searchResultRouteManager$delegate", "Lkotlin/Lazy;", "gotoCalendar", "", "uri", DmpRouteManager.BEGIN_TIME, "", DmpRouteManager.END_TIME, "windowing", "", "gotoFile", "path", DmpRouteManager.KEY_DOC_ID, "", "highlightWords", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", DmpRouteManager.KEY_CHUNK_ID, "gotoGallery", "mediaFrom", "curMediaId", "mediaIdList", "", "gotoMemory", "memoryId", "gotoNote", "localId", "highlightWordsChunkIdList", "gotoSettings", "intents", "Landroid/content/Intent;", "gotoShareFile", "gotoThirdAppFile", "pkg", "fileName", "gotoTodo", "jumpToDestination", "reference", "Lcom/oplus/dmp/sdk/aiask/data/Reference;", "shareFile", "aiask_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class DmpRouteManager {
    private static final String ARG_METHOD = "method";
    private static final String ARG_PATH = "path";
    private static final String ARG_URI = "uri";
    private static final String BEGIN_TIME = "beginTime";
    private static final String CALENDAR_EVENT = "CALENDAR_EVENT";
    private static final String END_TIME = "endTime";
    private static final String FILE = "FILE";
    private static final String GALLERY = "GALLERY";
    private static final String KEY_CHUNK_ID = "chunkId";
    private static final String KEY_CUR_MEDIA_ID = "cur-media-id";
    private static final String KEY_DOC_ID = "docId";
    private static final String KEY_FILE_NAME = "file_name";
    private static final String KEY_HIGHLIGHT_CHUNK_ID = "highlight_chunk_id";
    private static final String KEY_HIGHLIGHT_WORDS = "highlight_words";
    private static final String KEY_LOCAL_ID = "local_id";
    private static final String KEY_MEDIA_FROM = "media-from";
    private static final String KEY_MEMORY_ID = "memoryId";
    private static final String KEY_ORDER_MEDIA_ID_LIST = "order-media-id-list";
    private static final String KEY_PKG = "pkg";
    private static final String KEY_SETTINGS_INTENT = "intent";
    private static final String KEY_WINDOWING_MODE = "windowing_mode";
    private static final String MEMORY = "MEMORY";
    private static final String NOTE = "NOTE";
    private static final String ROUTE_TYPE = "ROUTE_TYPE";
    private static final String SETTINGS = "SETTINGS";
    private static final String SHARE = "share";
    private static final String TAG = "DmpRouteManager";
    private static final String THIRD_APP_FILE = "THIRD_APP_FILE";
    private static final String TODO = "TODO";
    public static final DmpRouteManager INSTANCE = new DmpRouteManager();
    private static final Lazy searchResultRouteManager$delegate = LazyKt.lazy(DmpRouteManager$searchResultRouteManager$2.INSTANCE);

    /* compiled from: DmpRouteManager.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[QueryScope.values().length];
            try {
                iArr[QueryScope.TODO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[QueryScope.NOTE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[QueryScope.MEMORY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[QueryScope.DOCUMENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[QueryScope.THIRD_FILE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[QueryScope.PICTURE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[QueryScope.CALENDAR.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[QueryScope.SETTINGS.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private DmpRouteManager() {
    }

    private final SearchResultRouteManager getSearchResultRouteManager() {
        return (SearchResultRouteManager) searchResultRouteManager$delegate.getValue();
    }

    private final void gotoCalendar(String str, long j, long j2, boolean z) {
        getSearchResultRouteManager().route(BundleKt.bundleOf(TuplesKt.to("method", CALENDAR_EVENT), TuplesKt.to("uri", str), TuplesKt.to(BEGIN_TIME, Long.valueOf(j)), TuplesKt.to(END_TIME, Long.valueOf(j2)), TuplesKt.to(KEY_WINDOWING_MODE, Boolean.valueOf(z))));
    }

    private final void gotoFile(String str, String str2, int i, ArrayList<String> arrayList, int i2, boolean z) {
        getSearchResultRouteManager().route(BundleKt.bundleOf(TuplesKt.to("method", FILE), TuplesKt.to("path", str2), TuplesKt.to("uri", str), TuplesKt.to(KEY_WINDOWING_MODE, Boolean.valueOf(z)), TuplesKt.to(KEY_DOC_ID, Integer.valueOf(i)), TuplesKt.to(KEY_CHUNK_ID, Integer.valueOf(i2)), TuplesKt.to(KEY_HIGHLIGHT_WORDS, arrayList)));
    }

    private final void gotoGallery(String str, String str2, List<String> list, boolean z) {
        getSearchResultRouteManager().route(BundleKt.bundleOf(TuplesKt.to("method", GALLERY), TuplesKt.to(KEY_MEDIA_FROM, str), TuplesKt.to(KEY_CUR_MEDIA_ID, str2), TuplesKt.to(KEY_ORDER_MEDIA_ID_LIST, list), TuplesKt.to(KEY_WINDOWING_MODE, Boolean.valueOf(z))));
    }

    private final void gotoMemory(int i, String str, boolean z) {
        getSearchResultRouteManager().route(BundleKt.bundleOf(TuplesKt.to("method", MEMORY), TuplesKt.to(KEY_DOC_ID, Integer.valueOf(i)), TuplesKt.to("memoryId", str), TuplesKt.to(KEY_WINDOWING_MODE, Boolean.valueOf(z))));
    }

    private final void gotoNote(String str, int i, ArrayList<String> arrayList, List<Integer> list, boolean z) {
        getSearchResultRouteManager().route(BundleKt.bundleOf(TuplesKt.to("method", NOTE), TuplesKt.to(KEY_DOC_ID, Integer.valueOf(i)), TuplesKt.to(KEY_LOCAL_ID, str), TuplesKt.to(KEY_HIGHLIGHT_WORDS, arrayList), TuplesKt.to(KEY_HIGHLIGHT_CHUNK_ID, list), TuplesKt.to(KEY_WINDOWING_MODE, Boolean.valueOf(z))));
    }

    private final void gotoSettings(Intent intent, boolean z) {
        getSearchResultRouteManager().route(BundleKt.bundleOf(TuplesKt.to("method", SETTINGS), TuplesKt.to("intent", intent), TuplesKt.to(KEY_WINDOWING_MODE, Boolean.valueOf(z))));
    }

    private final void gotoShareFile(String str, int i, int i2, boolean z) {
        getSearchResultRouteManager().route(BundleKt.bundleOf(TuplesKt.to("method", FILE), TuplesKt.to("path", str), TuplesKt.to(KEY_WINDOWING_MODE, Boolean.valueOf(z)), TuplesKt.to(KEY_DOC_ID, Integer.valueOf(i)), TuplesKt.to(KEY_CHUNK_ID, Integer.valueOf(i2)), TuplesKt.to(ROUTE_TYPE, SHARE)));
    }

    private final void gotoThirdAppFile(String str, String str2, boolean z) {
        getSearchResultRouteManager().route(BundleKt.bundleOf(TuplesKt.to("method", THIRD_APP_FILE), TuplesKt.to("pkg", str), TuplesKt.to(KEY_FILE_NAME, str2), TuplesKt.to(KEY_WINDOWING_MODE, Boolean.valueOf(z))));
    }

    private final void gotoTodo(String str, boolean z) {
        getSearchResultRouteManager().route(BundleKt.bundleOf(TuplesKt.to("method", TODO), TuplesKt.to(KEY_LOCAL_ID, str), TuplesKt.to(KEY_WINDOWING_MODE, Boolean.valueOf(z))));
    }

    @JvmStatic
    public static final void jumpToDestination(Reference reference, boolean z) {
        long j;
        long j2;
        Intrinsics.checkNotNullParameter(reference, "reference");
        Logger.d(TAG, "jumpToDestination, windowing: " + z, new Object[0]);
        switch (WhenMappings.$EnumSwitchMapping$0[reference.getDataType().ordinal()]) {
            case 1:
                INSTANCE.gotoTodo(((TodoReference) reference).getLocalId(), z);
                return;
            case 2:
                NoteReference noteReference = (NoteReference) reference;
                INSTANCE.gotoNote(noteReference.getLocalId(), reference.getDocID(), reference.getHighlightWords(), noteReference.getChunkIdList(), z);
                return;
            case 3:
                INSTANCE.gotoMemory(reference.getDocID(), ((MemoryReference) reference).getMemoryId(), z);
                return;
            case 4:
                FileReference fileReference = (FileReference) reference;
                INSTANCE.gotoFile(fileReference.getUri(), fileReference.getPath(), reference.getDocID(), reference.getHighlightWords(), fileReference.getChunkID(), z);
                return;
            case 5:
                ThirdFileReference thirdFileReference = (ThirdFileReference) reference;
                INSTANCE.gotoThirdAppFile(thirdFileReference.getPkg(), thirdFileReference.getFileName(), z);
                return;
            case 6:
                GalleryReference galleryReference = (GalleryReference) reference;
                DmpRouteManager dmpRouteManager = INSTANCE;
                String packageName = GlobalContext.getPackageName();
                Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
                dmpRouteManager.gotoGallery(packageName, galleryReference.getCurMediaId(), galleryReference.getMediaIdList(), z);
                return;
            case 7:
                CalendarReference calendarReference = (CalendarReference) reference;
                DmpRouteManager dmpRouteManager2 = INSTANCE;
                String uri = calendarReference.getUri();
                Long longOrNull = StringsKt.toLongOrNull(calendarReference.getStartTime());
                if (longOrNull != null) {
                    j = longOrNull.longValue();
                } else {
                    j = 0;
                }
                Long longOrNull2 = StringsKt.toLongOrNull(calendarReference.getEndTime());
                if (longOrNull2 != null) {
                    j2 = longOrNull2.longValue();
                } else {
                    j2 = 0;
                }
                dmpRouteManager2.gotoCalendar(uri, j, j2, z);
                return;
            case 8:
                INSTANCE.gotoSettings(((SettingsReference) reference).getIntent(), z);
                return;
            default:
                return;
        }
    }

    public static /* synthetic */ void jumpToDestination$default(Reference reference, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        jumpToDestination(reference, z);
    }

    @JvmStatic
    public static final void shareFile(Reference reference, boolean z) {
        Intrinsics.checkNotNullParameter(reference, "reference");
        Logger.d(TAG, "shareFile, windowing: " + z, new Object[0]);
        if (reference.getDataType() == QueryScope.DOCUMENT) {
            FileReference fileReference = (FileReference) reference;
            INSTANCE.gotoShareFile(fileReference.getPath(), reference.getDocID(), fileReference.getChunkID(), z);
        }
    }

    public static /* synthetic */ void shareFile$default(Reference reference, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        shareFile(reference, z);
    }
}
