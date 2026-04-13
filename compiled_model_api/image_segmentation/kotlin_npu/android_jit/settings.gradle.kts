/*
 * Copyright 2025 The Google AI Edge Authors. All Rights Reserved.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *       http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

pluginManagement {
  repositories {
    google {
      content {
        includeGroupByRegex("com\\.android.*")
        includeGroupByRegex("com\\.google.*")
        includeGroupByRegex("androidx.*")
      }
    }
    mavenCentral()
    gradlePluginPortal()
  }
}

dependencyResolutionManagement {
  repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
  repositories {
    google()
    mavenCentral()
  }
}

rootProject.name = "Image Segmentation"

include(":app")

fun optionalModuleExists(path: String): Boolean {
  val relativePath = path.removePrefix(":").replace(":", "/")
  val moduleDir = file(relativePath)
  return moduleDir.isDirectory &&
    (file("$relativePath/build.gradle").isFile || file("$relativePath/build.gradle.kts").isFile)
}

// NPU runtime libraries are distributed separately and may be absent locally.
listOf(
    ":litert_npu_runtime_libraries:runtime_strings",
    ":litert_npu_runtime_libraries:mediatek_runtime",
    ":litert_npu_runtime_libraries:qualcomm_runtime_v69",
    ":litert_npu_runtime_libraries:qualcomm_runtime_v73",
    ":litert_npu_runtime_libraries:qualcomm_runtime_v75",
    ":litert_npu_runtime_libraries:qualcomm_runtime_v79",
    ":litert_npu_runtime_libraries:qualcomm_runtime_v81",
  )
  .filter(::optionalModuleExists)
  .forEach(::include)
