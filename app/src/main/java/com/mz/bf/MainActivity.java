package com.mz.bf;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.appcompat.widget.PopupMenu;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.mz.bf.add_masrouf.AddMasroufActivity;
import com.mz.bf.addclient.AddClientActivity;
import com.mz.bf.addpayment.PaymentActivity;
import com.mz.bf.addreturns.AddReturnsFragment;
import com.mz.bf.addsalary.AddSalaryActivity;
import com.mz.bf.addvisit.AddVisitActivity;
import com.mz.bf.addvisit.VisitActivity;
import com.mz.bf.api.CodeSharedPreferance;
import com.mz.bf.api.MySharedPreference;
import com.mz.bf.api.RetrofitClientInstance;
import com.mz.bf.authentication.LoginModel;
import com.mz.bf.addbill.BillsFragment;
import com.mz.bf.client_safe.MandoubSafeActivity;
import com.mz.bf.clientaccounting.ClientAccountingActivity;
import com.mz.bf.clients.ClientsActivity;
import com.mz.bf.code.CodeActivity;
import com.mz.bf.allbills.AllBillsFragment;
import com.mz.bf.masroufat.MasroufatActivity;
import com.mz.bf.products.ProductsActivityActivity;
import com.mz.bf.profile.ProfileActivity;
import com.mz.bf.returns.ReturnsFragment;

public class MainActivity extends AppCompatActivity
        implements PopupMenu.OnMenuItemClickListener {

    BottomNavigationView homeNavigationView;
    Toolbar toolbar;
    MySharedPreference mySharedPreference;
    CodeSharedPreferance codeSharedPreferance;
    LoginModel loginModel;

    Fragment homefragment = new AllBillsFragment();
    Fragment billsFragment = new BillsFragment();
    Fragment discountbillFragment = new ReturnsFragment();
    Fragment withoutDiscountFragment = new AddReturnsFragment();
    Fragment active;
    FragmentManager fm = getSupportFragmentManager();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Must be BEFORE setContentView
        EdgeToEdge.enable(this);

        setContentView(R.layout.activity_main);

        homeNavigationView = findViewById(R.id.homeBottomnavigation);
        toolbar = findViewById(R.id.relative_toolbar);
        mySharedPreference = MySharedPreference.getInstance();
        codeSharedPreferance = CodeSharedPreferance.getInstance();
        loginModel = mySharedPreference.Get_UserData(this);

        // Fix toolbar pushed under status bar
        ViewCompat.setOnApplyWindowInsetsListener(toolbar, (view, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            view.setPadding(
                    view.getPaddingLeft(),
                    systemBars.top,
                    view.getPaddingRight(),
                    view.getPaddingBottom()
            );
            return insets;
        });

        // Fix bottom nav hidden under gesture bar
        ViewCompat.setOnApplyWindowInsetsListener(homeNavigationView, (view, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            view.setPadding(
                    view.getPaddingLeft(),
                    view.getPaddingTop(),
                    view.getPaddingRight(),
                    systemBars.bottom
            );
            return insets;
        });

        // Setup fragments
        fm.beginTransaction().add(R.id.fragment_container, homefragment, "1").hide(homefragment).commit();
        fm.beginTransaction().add(R.id.fragment_container, discountbillFragment, "2").hide(discountbillFragment).commit();
        fm.beginTransaction().add(R.id.fragment_container, withoutDiscountFragment, "3").hide(withoutDiscountFragment).commit();
        fm.beginTransaction().add(R.id.fragment_container, billsFragment, "4").show(billsFragment).commit();

        active = billsFragment;

        // Bottom navigation listener
        homeNavigationView.setOnItemSelectedListener(item -> {
            int id = item.getItemId();

            if (id == R.id.home2) {
                fm.beginTransaction().hide(active).replace(R.id.fragment_container, homefragment).show(homefragment).commit();
                active = homefragment;
            } else if (id == R.id.bills_of_month) {
                fm.beginTransaction().hide(active).replace(R.id.fragment_container, billsFragment).show(billsFragment).commit();
                active = billsFragment;
            } else if (id == R.id.invoice_discount) {
                fm.beginTransaction().hide(active).replace(R.id.fragment_container, discountbillFragment).show(discountbillFragment).commit();
                active = discountbillFragment;
            } else if (id == R.id.invoice_without_discount) {
                fm.beginTransaction().hide(active).replace(R.id.fragment_container, withoutDiscountFragment).show(withoutDiscountFragment).commit();
                active = withoutDiscountFragment;
            }

            return true;
        });

        homeNavigationView.setSelectedItemId(R.id.bills_of_month);
    }

    public void showpopup(View view) {
        // androidx PopupMenu with ContextThemeWrapper to keep your menuStyle
        PopupMenu menu = new PopupMenu(
                new ContextThemeWrapper(MainActivity.this, R.style.menuStyle),
                view
        );
        menu.setOnMenuItemClickListener(this);
        menu.inflate(R.menu.main_menu);
        menu.show();
    }

    @Override
    public boolean onMenuItemClick(MenuItem menuItem) {
        int id = menuItem.getItemId();

        if (id == R.id.add_client) {
            startActivity(new Intent(MainActivity.this, AddClientActivity.class));
        } else if (id == R.id.clients) {
            startActivity(new Intent(MainActivity.this, ClientsActivity.class));
        } else if (id == R.id.clientaccounting) {
            startActivity(new Intent(MainActivity.this, ClientAccountingActivity.class));
        } else if (id == R.id.profile) {
            startActivity(new Intent(MainActivity.this, ProfileActivity.class));
        } else if (id == R.id.add_salary) {
            startActivity(new Intent(MainActivity.this, AddSalaryActivity.class));
        } else if (id == R.id.add_payment) {
            startActivity(new Intent(MainActivity.this, PaymentActivity.class));
        } else if (id == R.id.add_visit) {
            startActivity(new Intent(MainActivity.this, AddVisitActivity.class));
        } else if (id == R.id.get_visits) {
            startActivity(new Intent(MainActivity.this, VisitActivity.class));
        } else if (id == R.id.products) {
            startActivity(new Intent(MainActivity.this, ProductsActivityActivity.class));
        } else if (id == R.id.safe) {
            startActivity(new Intent(MainActivity.this, MandoubSafeActivity.class));
        } else if (id == R.id.add_masrouf) {
            startActivity(new Intent(MainActivity.this, AddMasroufActivity.class));
        } else if (id == R.id.masroufat) {
            startActivity(new Intent(MainActivity.this, MasroufatActivity.class));
        } else if (id == R.id.logout) {
            mySharedPreference.ClearData(this);
            codeSharedPreferance.ClearData(this);
            RetrofitClientInstance.clear(this);
            startActivity(new Intent(MainActivity.this, CodeActivity.class));
            finish();
        }

        return true;
    }
}