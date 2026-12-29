package com.ledger.jz.ui;
import android.os.Bundle;
import com.ledger.jz.detail.vm.DetailListViewModel;
/** Root bill state survives view recreation; accounting queries remain in the original ViewModel. */
public class UiBillsViewModel extends DetailListViewModel {
 private final android.os.Handler ui=new android.os.Handler(android.os.Looper.getMainLooper());
 private final Runnable search=this::loadData;
 @Override public void setKeyWord(String value){if(java.util.Objects.equals(mKeyWord,value))return;mKeyWord=value;ui.removeCallbacks(search);ui.postDelayed(search,180);}
 @Override public void loadData(){ui.removeCallbacks(search);if(com.ledger.jz.BuildConfig.DEBUG)android.util.Log.d("UiBillsQuery","load");super.loadData();}
 @Override public void setSortByAmount(int sort){mSortType=sort;if(mDetailList!=null){if(mSearchModel.f1550j)mResetAdapter=true;loadData();}}
 @Override protected void onCleared(){ui.removeCallbacks(search);super.onCleared();}
 @Override public void onNoArguments(){if(mSearchModel==null)super.onNoArguments();}
 @Override public void setArguments(Bundle state){onNoArguments();}
}
