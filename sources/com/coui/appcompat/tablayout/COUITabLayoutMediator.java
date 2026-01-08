package com.coui.appcompat.tablayout;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.coui.appcompat.animation.COUIMoveEaseInterpolator;
import com.coui.appcompat.tablayout.COUITabLayout;
import com.coui.appcompat.viewpager.COUIViewPager2;
import com.oplus.aiunit.vision.if3;
import com.oplus.aiunit.vision.lda;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes5.dex */
public final class COUITabLayoutMediator {
    private static final int ALL_CUSTOM_TAB_VIEW = 2;
    private static final int INVALID_VALUE = -1;
    private static final int NO_CUSTOM_TAB_VIEW = 0;
    private static final int PART_CUSTOM_TAB_VIEW = 1;
    private static final String SELECT_TAB_NAME = "TabLayout.selectTab(TabLayout.Tab, boolean)";
    private static final String SET_SCROLL_POSITION_NAME = "TabLayout.setScrollPosition(int, float, boolean, boolean)";
    private static Method sSelectTab;
    private static Method sSetScrollPosition;
    private RecyclerView.Adapter mAdapter;
    private boolean mAttached;
    private final boolean mAutoRefresh;
    private int mCustomTabViewType;
    private int mLayoutResAll;
    private SparseIntArray mLayoutResIdMap;
    private final OnConfigureTabCallback mOnConfigureTabCallback;
    private TabLayoutOnPageChangeCallback mOnPageChangeCallback;
    private COUITabLayout.OnTabSelectedListener mOnTabSelectedListener;
    private RecyclerView.AdapterDataObserver mPagerAdapterObserver;
    private Map<Integer, String> mTabContentDescMap;
    @NonNull
    private final COUITabLayout mTabLayout;
    @NonNull
    private final COUIViewPager2 mViewPager;

    /* loaded from: classes5.dex */
    public interface OnConfigureTabCallback {
        void onConfigureTab(@NonNull COUITab cOUITab, int i);
    }

    /* loaded from: classes5.dex */
    public class PagerAdapterObserver extends RecyclerView.AdapterDataObserver {
        public PagerAdapterObserver() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onChanged() {
            COUITabLayoutMediator.this.populateTabsFromPagerAdapter();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeChanged(int i, int i2) {
            COUITabLayoutMediator.this.populateTabsFromPagerAdapter();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeInserted(int i, int i2) {
            COUITabLayoutMediator.this.populateTabsFromPagerAdapter();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeMoved(int i, int i2, int i3) {
            COUITabLayoutMediator.this.populateTabsFromPagerAdapter();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeRemoved(int i, int i2) {
            COUITabLayoutMediator.this.populateTabsFromPagerAdapter();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeChanged(int i, int i2, @Nullable Object obj) {
            COUITabLayoutMediator.this.populateTabsFromPagerAdapter();
        }
    }

    /* loaded from: classes5.dex */
    public static class TabLayoutOnPageChangeCallback extends ViewPager2.OnPageChangeCallback {
        private int mPreviousScrollState;
        private int mScrollState;
        private final WeakReference<COUITabLayout> mTabLayoutRef;
        private final WeakReference<COUIViewPager2> mViewPager2Ref;

        public TabLayoutOnPageChangeCallback(COUITabLayout cOUITabLayout, COUIViewPager2 cOUIViewPager2) {
            this.mTabLayoutRef = new WeakReference<>(cOUITabLayout);
            this.mViewPager2Ref = new WeakReference<>(cOUIViewPager2);
            reset();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageScrollStateChanged(int i) {
            this.mPreviousScrollState = this.mScrollState;
            this.mScrollState = i;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageScrolled(int i, float f, int i2) {
            boolean z;
            COUIViewPager2 cOUIViewPager2 = this.mViewPager2Ref.get();
            COUITabLayout cOUITabLayout = this.mTabLayoutRef.get();
            if (cOUITabLayout != null && cOUIViewPager2 != null && !cOUIViewPager2.isFakeDragging()) {
                int i3 = this.mScrollState;
                boolean z2 = true;
                if (i3 != 2 || this.mPreviousScrollState == 1) {
                    z = true;
                } else {
                    z = false;
                }
                if (i3 == 2 && this.mPreviousScrollState == 0) {
                    z2 = false;
                }
                if (i3 == 0 && this.mPreviousScrollState == 0 && f != 0.0f) {
                    ((RecyclerView) cOUIViewPager2.getChildAt(0)).scrollBy(i2, 0);
                    cOUITabLayout.selectTab(cOUITabLayout.getTabAt(i));
                } else {
                    COUITabLayoutMediator.setScrollPosition(cOUITabLayout, i, f, z, z2);
                }
                if (f == 0.0f && i != cOUITabLayout.getSelectedTabPosition()) {
                    cOUITabLayout.selectTab(cOUITabLayout.getTabAt(i));
                }
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageSelected(int i) {
            boolean z;
            COUITabLayout cOUITabLayout = this.mTabLayoutRef.get();
            if (cOUITabLayout != null && cOUITabLayout.getSelectedTabPosition() != i && i < cOUITabLayout.getTabCount()) {
                int i2 = this.mScrollState;
                if (i2 == 0 || (i2 == 2 && this.mPreviousScrollState == 0)) {
                    z = true;
                } else {
                    z = false;
                }
                COUITabLayoutMediator.selectTab(cOUITabLayout, cOUITabLayout.getTabAt(i), z);
            }
        }

        public void reset() {
            this.mScrollState = 0;
            this.mPreviousScrollState = 0;
        }
    }

    static {
        try {
            Class cls = Boolean.TYPE;
            Method declaredMethod = COUITabLayout.class.getDeclaredMethod("setScrollPosition", Integer.TYPE, Float.TYPE, cls, cls);
            sSetScrollPosition = declaredMethod;
            declaredMethod.setAccessible(true);
            Method declaredMethod2 = COUITabLayout.class.getDeclaredMethod("selectTab", COUITab.class, cls);
            sSelectTab = declaredMethod2;
            declaredMethod2.setAccessible(true);
        } catch (NoSuchMethodException unused) {
            throw new IllegalStateException("Can't reflect into method TabLayout.setScrollPosition(int, float, boolean, boolean)");
        }
    }

    public COUITabLayoutMediator(@NonNull COUITabLayout cOUITabLayout, @NonNull COUIViewPager2 cOUIViewPager2, @NonNull OnConfigureTabCallback onConfigureTabCallback) {
        this(cOUITabLayout, cOUIViewPager2, true, onConfigureTabCallback);
    }

    public static void selectTab(COUITabLayout cOUITabLayout, COUITab cOUITab, boolean z) {
        try {
            Method method = sSelectTab;
            if (method != null) {
                method.invoke(cOUITabLayout, cOUITab, Boolean.valueOf(z));
            } else {
                throwMethodNotFound(SELECT_TAB_NAME);
            }
        } catch (Exception unused) {
            while (true) {
                throwInvokeFailed(SELECT_TAB_NAME);
                return;
            }
        }
    }

    public static void setScrollPosition(COUITabLayout cOUITabLayout, int i, float f, boolean z, boolean z2) {
        try {
            Method method = sSetScrollPosition;
            if (method != null) {
                method.invoke(cOUITabLayout, Integer.valueOf(i), Float.valueOf(f), Boolean.valueOf(z), Boolean.valueOf(z2));
            } else {
                throwMethodNotFound(SET_SCROLL_POSITION_NAME);
            }
        } catch (Exception unused) {
            while (true) {
                throwInvokeFailed(SET_SCROLL_POSITION_NAME);
                return;
            }
        }
    }

    private static void throwInvokeFailed(String str) {
        throw new IllegalStateException(lda.b("Couldn't invoke method ", str));
    }

    private static void throwMethodNotFound(String str) {
        throw new IllegalStateException(if3.a("Method ", str, " not found"));
    }

    public void attach() {
        if (!this.mAttached) {
            RecyclerView.Adapter adapter = this.mViewPager.getAdapter();
            this.mAdapter = adapter;
            if (adapter != null) {
                this.mAttached = true;
                TabLayoutOnPageChangeCallback tabLayoutOnPageChangeCallback = new TabLayoutOnPageChangeCallback(this.mTabLayout, this.mViewPager);
                this.mOnPageChangeCallback = tabLayoutOnPageChangeCallback;
                this.mViewPager.registerOnPageChangeCallback(tabLayoutOnPageChangeCallback);
                ViewPagerOnTabSelectedListener viewPagerOnTabSelectedListener = new ViewPagerOnTabSelectedListener(this.mViewPager);
                this.mOnTabSelectedListener = viewPagerOnTabSelectedListener;
                this.mTabLayout.addOnTabSelectedListener(viewPagerOnTabSelectedListener);
                if (this.mAutoRefresh) {
                    PagerAdapterObserver pagerAdapterObserver = new PagerAdapterObserver();
                    this.mPagerAdapterObserver = pagerAdapterObserver;
                    this.mAdapter.registerAdapterDataObserver(pagerAdapterObserver);
                }
                populateTabsFromPagerAdapter();
                this.mTabLayout.setScrollPosition(this.mViewPager.getCurrentItem(), 0.0f, true);
                return;
            }
            throw new IllegalStateException("TabLayoutMediator attached before ViewPager2 has an adapter");
        }
        throw new IllegalStateException("TabLayoutMediator is already attached");
    }

    public void detach() {
        if (this.mAutoRefresh) {
            this.mAdapter.unregisterAdapterDataObserver(this.mPagerAdapterObserver);
        }
        this.mTabLayout.removeOnTabSelectedListener(this.mOnTabSelectedListener);
        this.mViewPager.unregisterOnPageChangeCallback(this.mOnPageChangeCallback);
        this.mPagerAdapterObserver = null;
        this.mOnTabSelectedListener = null;
        this.mOnPageChangeCallback = null;
        this.mAttached = false;
    }

    public void populateTabsFromPagerAdapter() {
        this.mTabLayout.removeAllTabs();
        RecyclerView.Adapter adapter = this.mAdapter;
        if (adapter != null) {
            int itemCount = adapter.getItemCount();
            for (int i = 0; i < itemCount; i++) {
                COUITab newTab = this.mTabLayout.newTab();
                int i2 = this.mCustomTabViewType;
                if (i2 != 1) {
                    if (i2 == 2) {
                        newTab.setCustomView(this.mLayoutResAll);
                    }
                } else if (this.mLayoutResIdMap.get(i, -1) != -1) {
                    newTab.setCustomView(this.mLayoutResIdMap.get(i));
                }
                String str = this.mTabContentDescMap.get(Integer.valueOf(i));
                if (str != null) {
                    newTab.setContentDescription(str);
                }
                this.mOnConfigureTabCallback.onConfigureTab(newTab, i);
                this.mTabLayout.addTab(newTab, false);
            }
            if (itemCount > 0) {
                int currentItem = this.mViewPager.getCurrentItem();
                COUITab tabAt = this.mTabLayout.getTabAt(currentItem);
                if (!(currentItem == this.mTabLayout.getSelectedTabPosition() || tabAt == null)) {
                    tabAt.select();
                }
            }
        }
    }

    public void setTabCustomView(@LayoutRes int i) {
        this.mCustomTabViewType = 2;
        this.mLayoutResAll = i;
        if (this.mAttached) {
            populateTabsFromPagerAdapter();
            this.mTabLayout.setScrollPosition(this.mViewPager.getCurrentItem(), 0.0f, true);
        }
    }

    public COUITabLayoutMediator(@NonNull COUITabLayout cOUITabLayout, @NonNull COUIViewPager2 cOUIViewPager2, boolean z, @NonNull OnConfigureTabCallback onConfigureTabCallback) {
        this.mTabLayout = cOUITabLayout;
        cOUITabLayout.setUpdateindicatorposition(true);
        this.mViewPager = cOUIViewPager2;
        this.mAutoRefresh = z;
        this.mOnConfigureTabCallback = onConfigureTabCallback;
        this.mCustomTabViewType = 0;
        this.mLayoutResIdMap = new SparseIntArray();
        this.mTabContentDescMap = new HashMap();
    }

    public void setTabCustomView(@LayoutRes int i, int i2) {
        setTabCustomView(i, i2, null);
    }

    public void setTabCustomView(@LayoutRes int i, int i2, String str) {
        this.mCustomTabViewType = 1;
        this.mLayoutResIdMap.put(i2, i);
        this.mTabContentDescMap.put(Integer.valueOf(i2), str);
        if (this.mAttached) {
            populateTabsFromPagerAdapter();
            this.mTabLayout.setScrollPosition(this.mViewPager.getCurrentItem(), 0.0f, true);
        }
    }

    /* loaded from: classes5.dex */
    public static class ViewPagerOnTabSelectedListener implements COUITabLayout.OnTabSelectedListener {
        private int[] mScrollDistanceAndDuration = new int[2];
        private PathInterpolator mScrollPathInterpolator = new COUIMoveEaseInterpolator();
        private final COUIViewPager2 mViewPager;

        public ViewPagerOnTabSelectedListener(COUIViewPager2 cOUIViewPager2) {
            this.mViewPager = cOUIViewPager2;
        }

        private void getScrollDistanceAndDuration(LinearLayoutManager linearLayoutManager, RecyclerView recyclerView, int i) {
            View findViewByPosition;
            int[] iArr = this.mScrollDistanceAndDuration;
            iArr[0] = 0;
            iArr[1] = 0;
            int findFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
            if (findFirstVisibleItemPosition != -1 && (findViewByPosition = linearLayoutManager.findViewByPosition(findFirstVisibleItemPosition)) != null) {
                int leftDecorationWidth = linearLayoutManager.getLeftDecorationWidth(findViewByPosition);
                int rightDecorationWidth = linearLayoutManager.getRightDecorationWidth(findViewByPosition);
                ViewGroup.LayoutParams layoutParams = findViewByPosition.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    leftDecorationWidth += marginLayoutParams.leftMargin;
                    rightDecorationWidth += marginLayoutParams.rightMargin;
                }
                int width = findViewByPosition.getWidth() + leftDecorationWidth + rightDecorationWidth;
                int left = (findViewByPosition.getLeft() - leftDecorationWidth) - recyclerView.getPaddingLeft();
                if (linearLayoutManager.getLayoutDirection() == 1) {
                    width = -width;
                }
                int i2 = ((i - findFirstVisibleItemPosition) * width) + left;
                int[] iArr2 = this.mScrollDistanceAndDuration;
                iArr2[0] = i2;
                iArr2[1] = getScrollDuration(Math.abs(i2), Math.abs(width));
            }
        }

        private int getScrollDuration(int i, int i2) {
            float f = (float) (i2 * 3);
            if (i <= i2) {
                return 350;
            }
            float f2 = (float) i;
            if (f2 > f) {
                return 650;
            }
            return (int) (((f2 / f) * 300.0f) + 350.0f);
        }

        @Override // com.coui.appcompat.tablayout.COUITabLayout.OnTabSelectedListener
        public void onTabSelected(COUITab cOUITab) {
            RecyclerView.Adapter adapter;
            if (cOUITab.mView.getSelectedByClick() && (adapter = this.mViewPager.getAdapter()) != null && adapter.getItemCount() > 0) {
                int min = Math.min(Math.max(cOUITab.getPosition(), 0), adapter.getItemCount() - 1);
                if (this.mViewPager.getChildAt(0) instanceof RecyclerView) {
                    this.mViewPager.setCurrentItemWithoutAnimation(min);
                    RecyclerView recyclerView = (RecyclerView) this.mViewPager.getChildAt(0);
                    LinearLayoutManager linearLayoutManager = (LinearLayoutManager) recyclerView.getLayoutManager();
                    if (linearLayoutManager != null) {
                        getScrollDistanceAndDuration(linearLayoutManager, recyclerView, min);
                        this.mViewPager.beginFakeDrag();
                        int[] iArr = this.mScrollDistanceAndDuration;
                        recyclerView.smoothScrollBy(iArr[0], 0, this.mScrollPathInterpolator, iArr[1]);
                    }
                }
            }
        }

        @Override // com.coui.appcompat.tablayout.COUITabLayout.OnTabSelectedListener
        public void onTabReselected(COUITab cOUITab) {
        }

        @Override // com.coui.appcompat.tablayout.COUITabLayout.OnTabSelectedListener
        public void onTabUnselected(COUITab cOUITab) {
        }
    }
}
