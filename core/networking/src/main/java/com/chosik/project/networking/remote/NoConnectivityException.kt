package com.chosik.project.networking.remote

import java.io.IOException

class NoConnectivityException(message: String = "No Internet Connection") : IOException(message)