package com.cxincx.jz.setting.backup;
import android.content.Context;import android.content.Intent;import android.os.Bundle;
import com.cxincx.base.activity.BaseViewModel;import com.cxincx.jz.base.XxActivity;import com.cxincx.jz.databinding.BackupLoginActivityBinding;import com.cxincx.jz.R;
public class BackupLoginActivity extends XxActivity<BaseViewModel>{
 public BackupLoginActivityBinding mBinding;
 public void initContentView(){mBinding=BackupLoginActivityBinding.inflate(getLayoutInflater());setContentView(mBinding.getRoot());}
 public void initView(BaseViewModel model){mBinding.tvInfo.setOnClickListener(v->com.cxincx.jz.setting.HelpActivity.start(this,"file:///android_asset/support/backup/8.html"));mBinding.rgType.setOnCheckedChangeListener((g,id)->mBinding.btnConfirm.setText(id==R.id.jgy?R.string.backup_login_btn_jgy:R.string.backup_login_btn_webdav));mBinding.rgType.check(new i4.d().h()?R.id.jgy:R.id.webdav);mBinding.btnConfirm.setOnClickListener(v->WebDavSettingActivity.start(this,mBinding.rgType.getCheckedRadioButtonId()==R.id.jgy));}
 public void finishOnSuccess(){if(!new i4.d().a())return;da.e.b().e(new f4.a());com.hjq.toast.Toaster.show(R.string.backup_web_login_save_success);finish();}
 public BaseViewModel initViewModel(Bundle state){return null;}
 public void onCreate(Bundle state){super.onCreate(state);da.e.b().i(this);}public void onDestroy(){super.onDestroy();da.e.b().k(this);}
 @da.k(threadMode=org.greenrobot.eventbus.ThreadMode.MAIN) public void onEventWebLoginEvent(f4.c event){if(!"webdav".equals(event.f6275a))return;if(event.f6276b){da.e.b().e(new f4.a());com.hjq.toast.Toaster.show(R.string.backup_web_login_save_success);finish();}else com.hjq.toast.Toaster.show((CharSequence)event.c);}
 // Inert compatibility targets for old generated callbacks; there is no authorization or SDK initialization.
 public void loadAliyunpanInfo(){}public void loadAliyunpanSecret(){}public void loginAliyunpan(){}
 public static void startForAliyunpanToken(Context context){context.startActivity(new Intent(context,BackupLoginActivity.class));}
}
