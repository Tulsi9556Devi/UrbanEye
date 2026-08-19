package com.example.urbaneye.uidesign.complaint

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.urbaneye.navigation.Screen
import com.example.urbaneye.viewmodel.ComplaintViewModel
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.flow.collectLatest
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import android.net.Uri
import java.io.File
import android.location.Geocoder
import com.example.urbaneye.utils.LocationHelper
import com.example.urbaneye.data.remote.FirestoreService

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ComplaintScreen(

    navController: NavController

) {

    val context = LocalContext.current
    val locationHelper = remember {

        LocationHelper(context)

    }

    val viewModel: ComplaintViewModel = viewModel()

    var citizenName by remember {

        mutableStateOf("Loading...")

    }

    val firestoreService = remember {

        FirestoreService()

    }

    val complaintDate = remember {

        SimpleDateFormat(

            "dd MMM yyyy, hh:mm a",

            Locale.getDefault()

        ).format(Date())

    }

    var title by remember {

        mutableStateOf("")

    }

    var description by remember {

        mutableStateOf("")

    }

    var category by remember {

        mutableStateOf("")

    }

    var image by remember {

        mutableStateOf<Bitmap?>(null)

    }

    var address by remember {

        mutableStateOf("Fetching location...")

    }

    var latitude by remember {

        mutableStateOf(0.0)

    }

    var longitude by remember {

        mutableStateOf(0.0)

    }

    var loadingLocation by remember {

        mutableStateOf(true)

    }

    val imagePathFlow =

        navController.currentBackStackEntry
            ?.savedStateHandle
            ?.getStateFlow<String?>(
                "capturedImage",
                null
            )

    val imagePath by

    imagePathFlow?.collectAsState()

        ?: remember {

            mutableStateOf(null)

        }

    LaunchedEffect(imagePath) {

        imagePath?.let {

            image = BitmapFactory.decodeFile(it)

        }

    }
    LaunchedEffect(Unit) {

        val user = firestoreService.getCurrentUser()

        citizenName = user?.fullName ?: "Citizen"

        locationHelper.getCurrentLocation(

            onSuccess = { location ->

                latitude = location.latitude

                longitude = location.longitude

                try {

                    val geocoder = Geocoder(context)

                    val addresses = geocoder.getFromLocation(

                        latitude,

                        longitude,

                        1

                    )

                    address = if (!addresses.isNullOrEmpty()) {

                        addresses[0].getAddressLine(0)

                    }

                    else {

                        "Location Found"

                    }

                }

                catch (_: Exception) {

                    address = "$latitude, $longitude"

                }

                loadingLocation = false

            },

            onFailure = {

                loadingLocation = false

                address = "Unable to fetch location"

            }

        )

    }
    Scaffold(

        topBar = {

            CenterAlignedTopAppBar(

                title = {

                    Text("Register Complaint")

                },

                navigationIcon = {

                    IconButton(

                        onClick = {

                            navController.popBackStack()

                        }

                    ) {

                        Icon(

                            imageVector = Icons.Default.ArrowBack,

                            contentDescription = null

                        )

                    }

                }

            )

        }

    ) { padding ->

        LazyColumn(

            modifier = Modifier
                .fillMaxSize()
                .padding(padding),

            contentPadding = PaddingValues(20.dp),

            verticalArrangement = Arrangement.spacedBy(18.dp)

        ) {

            item {

                ReadOnlyField(

                    label = "Citizen Name",

                    value = citizenName

                )

            }

            item {

                ReadOnlyField(

                    label = "Date",

                    value = complaintDate

                )

            }

            item {

                ComplaintImageCard(

                    image = image,

                    onCameraClick = {

                        navController.navigate(

                            Screen.Camera.route

                        )

                    }

                )

            }

            item {

                LocationCard(

                    location = address,

                    isLoading = loadingLocation

                )

            }

            item {

                Text(

                    "Complaint Title",

                    style = MaterialTheme.typography.titleMedium

                )

                Spacer(

                    modifier = Modifier.height(8.dp)

                )

                OutlinedTextField(

                    value = title,

                    onValueChange = {

                        title = it

                    },

                    modifier = Modifier.fillMaxWidth(),

                    shape = RoundedCornerShape(18.dp),

                    placeholder = {

                        Text(

                            "Example: Large pothole near bus stop"

                        )

                    },

                    colors = OutlinedTextFieldDefaults.colors(

                        focusedBorderColor =

                            MaterialTheme.colorScheme.primary

                    )

                )

            }

            item {

                CategorySection(

                    selectedCategory = category,

                    onCategorySelected = {

                        category = it

                    }

                )

            }

            item {

                DescriptionSection(

                    description = description,

                    onDescriptionChange = {

                        description = it

                    }

                )

            }

            item {

                SubmitComplaintButton(

                    loading = viewModel.isLoading

                ) {

                    when {

                        image == null -> {

                            Toast.makeText(

                                context,

                                "Capture complaint image first",

                                Toast.LENGTH_SHORT

                            ).show()

                        }

                        title.isBlank() -> {

                            Toast.makeText(

                                context,

                                "Enter complaint title",

                                Toast.LENGTH_SHORT

                            ).show()

                        }

                        category.isBlank() -> {

                            Toast.makeText(

                                context,

                                "Select complaint category",

                                Toast.LENGTH_SHORT

                            ).show()

                        }

                        description.length < 15 -> {

                            Toast.makeText(

                                context,

                                "Description should contain at least 15 characters",

                                Toast.LENGTH_SHORT

                            ).show()

                        }

                        else -> {

                            imagePath?.let {

                                viewModel.submitComplaint(

                                    title = title,

                                    description = description,

                                    category = category,

                                    imageUri = Uri.fromFile(

                                        File(it)

                                    ),

                                    latitude = latitude,

                                    longitude = longitude,

                                    address = address

                                )

                            }

                        }

                    }

                }

            }

            item {

                Spacer(

                    modifier = Modifier.height(30.dp)

                )

            }

        }

    }
    LaunchedEffect(

        viewModel.submitSuccess

    ) {

        if (viewModel.submitSuccess) {

            Toast.makeText(

                context,

                "Complaint Submitted Successfully",

                Toast.LENGTH_SHORT

            ).show()

            viewModel.resetState()

            navController.previousBackStackEntry
                ?.savedStateHandle
                ?.remove<String>("capturedImage")

            navController.navigate(

                Screen.Dashboard.route

            ) {

                popUpTo(

                    Screen.Dashboard.route

                ) {

                    inclusive = false

                }

            }

        }

    }

    LaunchedEffect(

        viewModel.errorMessage

    ) {

        viewModel.errorMessage?.let {

            Toast.makeText(

                context,

                it,

                Toast.LENGTH_LONG

            ).show()

        }

    }
}
