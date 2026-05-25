package com.Khairan.reader;

import android.animation.*;
import android.app.*;
import android.content.*;
import android.content.res.*;
import android.graphics.*;
import android.graphics.drawable.*;
import android.media.*;
import android.net.*;
import android.os.*;
import android.text.*;
import android.text.style.*;
import android.util.*;
import android.view.*;
import android.view.View.*;
import android.view.animation.*;
import android.webkit.*;
import android.widget.*;
import android.widget.LinearLayout;
import androidx.annotation.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.*;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.button.*;
import java.io.*;
import java.text.*;
import java.util.*;
import java.util.regex.*;
import org.json.*;
import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.pdf.PdfRenderer;
import android.net.Uri;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.view.LayoutInflater;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

   

public class MainActivity extends AppCompatActivity {
	
	private Toolbar _toolbar;
	private AppBarLayout _app_bar;
	private CoordinatorLayout _coordinator;
	
	private LinearLayout linear1;
	private RecyclerView recyclerPages;
	private MaterialButton btnOpenPdf;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.main);
		initialize(_savedInstanceState);
		initializeLogic();
	}
	
	private void initialize(Bundle _savedInstanceState) {
		_app_bar = findViewById(R.id._app_bar);
		_coordinator = findViewById(R.id._coordinator);
		_toolbar = findViewById(R.id._toolbar);
		setSupportActionBar(_toolbar);
		getSupportActionBar().setDisplayHomeAsUpEnabled(true);
		getSupportActionBar().setHomeButtonEnabled(true);
		_toolbar.setNavigationOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _v) {
				onBackPressed();
			}
		});
		linear1 = findViewById(R.id.linear1);
		recyclerPages = findViewById(R.id.recyclerPages);
		btnOpenPdf = findViewById(R.id.btnOpenPdf);
	}
	
	private void initializeLogic() {
		getSupportActionBar().setDisplayHomeAsUpEnabled(false);
				getSupportActionBar().setHomeButtonEnabled(false);
			
		        recyclerPages.setLayoutManager(new LinearLayoutManager(this));
		        adapter = new PdfPageAdapter();
		        recyclerPages.setAdapter(adapter);
		
		        btnOpenPdf.setOnClickListener(v -> pickPdf());
		    
		
		    
	}
	
	public void _test() {
	}
	private PdfPageAdapter adapter;
	
	    private ParcelFileDescriptor fileDescriptor;
	    private PdfRenderer pdfRenderer;
	
	    // Modern activity result launcher
	    private final ActivityResultLauncher<Intent> pickPdfLauncher =
	            registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
		                if (result.getResultCode() == Activity.RESULT_OK && result.getData() != null) {
			                    Uri uri = result.getData().getData();
			                    if (uri != null) {
				                        openPdf(uri);
				                    }
			                }
		            });
	
	    
	private void pickPdf() {
		    _clickAnimation(btnOpenPdf);
		        Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
		        intent.addCategory(Intent.CATEGORY_OPENABLE);
		        intent.setType("application/pdf");
		        pickPdfLauncher.launch(intent);
		    }
	
	    private void openPdf(Uri uri) {
		        try {
			            // Close previous renderer if exists
			            closeRenderer();
			
			            fileDescriptor = getContentResolver().openFileDescriptor(uri, "r");
			            if (fileDescriptor == null) return;
			
			            pdfRenderer = new PdfRenderer(fileDescriptor);
			            adapter.setPages(pdfRenderer.getPageCount());
			            adapter.notifyDataSetChanged();
			
			            //Toast.makeText(this, "PDF loaded – " + pdfRenderer.getPageCount() + " pages", Toast.LENGTH_SHORT).show();
			
			        } catch (Exception e) {
			            Toast.makeText(this, "Cannot open PDF: " + e.getMessage(), Toast.LENGTH_LONG).show();
			            e.printStackTrace();
			        }
		    }
	
	    private void closeRenderer() {
		        if (pdfRenderer != null) {
			            pdfRenderer.close();
			            pdfRenderer = null;
			        }
		        if (fileDescriptor != null) {
			            try {
				                fileDescriptor.close();
				            } catch (IOException e) {
				                e.printStackTrace();
				            }
			            fileDescriptor = null;
			        }
		    }
	
	    @Override
	    protected void onDestroy() {
		        super.onDestroy();
		        closeRenderer();
		    }
	
	    // ────────────────────────────────────────────────
	    //                  Adapter
	    // ────────────────────────────────────────────────
	    class PdfPageAdapter extends RecyclerView.Adapter<PdfPageAdapter.PageViewHolder> {
		
		        private int pageCount = 0;
		
		        void setPages(int count) {
			            this.pageCount = count;
			        }
		
		        @NonNull
		        @Override
		        public PageViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
			            View view = LayoutInflater.from(parent.getContext())
			                    .inflate(R.layout.item_pdf_page, parent, false);
			            return new PageViewHolder(view);
			        }
		
		        @Override
		        public void onBindViewHolder(@NonNull PageViewHolder holder, int position) {
			            if (pdfRenderer == null) return;
			
			            try (PdfRenderer.Page page = pdfRenderer.openPage(position)) {
				                Bitmap bitmap = Bitmap.createBitmap(
				                        page.getWidth(),
				                        page.getHeight(),
				                        Bitmap.Config.ARGB_8888);
				
				                page.render(bitmap, null, null, PdfRenderer.Page.RENDER_MODE_FOR_DISPLAY);
				
				                holder.imageView.setImageBitmap(bitmap);
				            } catch (Exception e) {
				                e.printStackTrace();
				            }
			        }
		
		        @Override
		        public int getItemCount() {
			            return pageCount;
			        }
		
		        class PageViewHolder extends RecyclerView.ViewHolder {
			            ImageView imageView;
			
			            PageViewHolder(@NonNull View itemView) {
				                super(itemView);
				                imageView = itemView.findViewById(R.id.image_page);
				            }
			        }
		    
	}
	
	
	public void _clickAnimation(final View _view) {
		ScaleAnimation fade_in = new ScaleAnimation(0.9f, 1f, 0.9f, 1f, Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 0.7f);
		fade_in.setDuration(300);
		fade_in.setFillAfter(true);
		_view.startAnimation(fade_in);
		//aauraparti YouTube channel//
	}
	
}