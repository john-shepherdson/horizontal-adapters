# service_registry_python_client_admin.ServiceAdminApi

All URIs are relative to *https://providers.sandbox.eosc-beyond.eu/api*

Method | HTTP request | Description
------------- | ------------- | -------------
[**add_bulk2**](ServiceAdminApi.md#add_bulk2) | **POST** /service/addBulk | 
[**add_bundle**](ServiceAdminApi.md#add_bundle) | **POST** /service/bundle | 
[**audit_service**](ServiceAdminApi.md#audit_service) | **PATCH** /service/auditResource/{prefix}/{suffix} | 
[**change_provider1**](ServiceAdminApi.md#change_provider1) | **POST** /service/changeProvider | 
[**delete_bundle**](ServiceAdminApi.md#delete_bundle) | **DELETE** /service/bundle/{prefix}/{suffix} | 
[**get_all_bundles**](ServiceAdminApi.md#get_all_bundles) | **GET** /service/bundle/all | 
[**get_all_services_for_admin_page**](ServiceAdminApi.md#get_all_services_for_admin_page) | **GET** /service/adminPage/all | 
[**get_random_resources1**](ServiceAdminApi.md#get_random_resources1) | **GET** /service/randomResources | 
[**pending_templates1**](ServiceAdminApi.md#pending_templates1) | **GET** /service/pending/all | 
[**send_email_notifications_to_providers_with_outdated_resources1**](ServiceAdminApi.md#send_email_notifications_to_providers_with_outdated_resources1) | **GET** /service/sendEmailForOutdatedResource/{prefix}/{suffix} | 
[**suspend_service**](ServiceAdminApi.md#suspend_service) | **PUT** /service/suspend | Suspends a specific Service.
[**update_bundle**](ServiceAdminApi.md#update_bundle) | **PUT** /service/bundle | 
[**verify_resource**](ServiceAdminApi.md#verify_resource) | **PATCH** /service/verifyResource/{prefix}/{suffix} | 


# **add_bulk2**
> add_bulk2(service_bundle)

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import service_registry_python_client_admin
from service_registry_python_client_admin.models.service_bundle import ServiceBundle
from service_registry_python_client_admin.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = service_registry_python_client_admin.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = service_registry_python_client_admin.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with service_registry_python_client_admin.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = service_registry_python_client_admin.ServiceAdminApi(api_client)
    service_bundle = [service_registry_python_client_admin.ServiceBundle()] # List[ServiceBundle] | 

    try:
        api_instance.add_bulk2(service_bundle)
    except Exception as e:
        print("Exception when calling ServiceAdminApi->add_bulk2: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **service_bundle** | [**List[ServiceBundle]**](ServiceBundle.md)|  | 

### Return type

void (empty response body)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: Not defined

### HTTP response details

| Status code | Description | Response headers |
|-------------|-------------|------------------|
**200** | OK |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **add_bundle**
> ServiceBundle add_bundle(service_bundle)

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import service_registry_python_client_admin
from service_registry_python_client_admin.models.service_bundle import ServiceBundle
from service_registry_python_client_admin.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = service_registry_python_client_admin.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = service_registry_python_client_admin.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with service_registry_python_client_admin.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = service_registry_python_client_admin.ServiceAdminApi(api_client)
    service_bundle = service_registry_python_client_admin.ServiceBundle() # ServiceBundle | 

    try:
        api_response = api_instance.add_bundle(service_bundle)
        print("The response of ServiceAdminApi->add_bundle:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling ServiceAdminApi->add_bundle: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **service_bundle** | [**ServiceBundle**](ServiceBundle.md)|  | 

### Return type

[**ServiceBundle**](ServiceBundle.md)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details

| Status code | Description | Response headers |
|-------------|-------------|------------------|
**200** | OK |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **audit_service**
> ServiceBundle audit_service(prefix, suffix, catalogue_id, action_type, comment=comment)

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import service_registry_python_client_admin
from service_registry_python_client_admin.models.service_bundle import ServiceBundle
from service_registry_python_client_admin.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = service_registry_python_client_admin.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = service_registry_python_client_admin.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with service_registry_python_client_admin.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = service_registry_python_client_admin.ServiceAdminApi(api_client)
    prefix = 'prefix_example' # str | The left part of the ID before the '/'
    suffix = 'suffix_example' # str | The right part of the ID after the '/'
    catalogue_id = 'catalogue_id_example' # str | 
    action_type = 'action_type_example' # str | 
    comment = 'comment_example' # str |  (optional)

    try:
        api_response = api_instance.audit_service(prefix, suffix, catalogue_id, action_type, comment=comment)
        print("The response of ServiceAdminApi->audit_service:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling ServiceAdminApi->audit_service: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **prefix** | **str**| The left part of the ID before the &#39;/&#39; | 
 **suffix** | **str**| The right part of the ID after the &#39;/&#39; | 
 **catalogue_id** | **str**|  | 
 **action_type** | **str**|  | 
 **comment** | **str**|  | [optional] 

### Return type

[**ServiceBundle**](ServiceBundle.md)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

### HTTP response details

| Status code | Description | Response headers |
|-------------|-------------|------------------|
**200** | OK |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **change_provider1**
> change_provider1(resource_id, new_provider, comment=comment)

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import service_registry_python_client_admin
from service_registry_python_client_admin.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = service_registry_python_client_admin.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = service_registry_python_client_admin.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with service_registry_python_client_admin.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = service_registry_python_client_admin.ServiceAdminApi(api_client)
    resource_id = 'resource_id_example' # str | 
    new_provider = 'new_provider_example' # str | 
    comment = 'comment_example' # str |  (optional)

    try:
        api_instance.change_provider1(resource_id, new_provider, comment=comment)
    except Exception as e:
        print("Exception when calling ServiceAdminApi->change_provider1: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **resource_id** | **str**|  | 
 **new_provider** | **str**|  | 
 **comment** | **str**|  | [optional] 

### Return type

void (empty response body)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: Not defined

### HTTP response details

| Status code | Description | Response headers |
|-------------|-------------|------------------|
**200** | OK |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **delete_bundle**
> ServiceBundle delete_bundle(prefix, suffix, catalogue_id=catalogue_id)

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import service_registry_python_client_admin
from service_registry_python_client_admin.models.service_bundle import ServiceBundle
from service_registry_python_client_admin.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = service_registry_python_client_admin.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = service_registry_python_client_admin.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with service_registry_python_client_admin.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = service_registry_python_client_admin.ServiceAdminApi(api_client)
    prefix = 'prefix_example' # str | The left part of the ID before the '/'
    suffix = 'suffix_example' # str | The right part of the ID after the '/'
    catalogue_id = 'eosc' # str |  (optional) (default to 'eosc')

    try:
        api_response = api_instance.delete_bundle(prefix, suffix, catalogue_id=catalogue_id)
        print("The response of ServiceAdminApi->delete_bundle:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling ServiceAdminApi->delete_bundle: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **prefix** | **str**| The left part of the ID before the &#39;/&#39; | 
 **suffix** | **str**| The right part of the ID after the &#39;/&#39; | 
 **catalogue_id** | **str**|  | [optional] [default to &#39;eosc&#39;]

### Return type

[**ServiceBundle**](ServiceBundle.md)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

### HTTP response details

| Status code | Description | Response headers |
|-------------|-------------|------------------|
**200** | OK |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **get_all_bundles**
> PagingServiceBundle get_all_bundles(keyword=keyword, var_from=var_from, quantity=quantity, sort=sort, order=order, catalogue=catalogue)

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import service_registry_python_client_admin
from service_registry_python_client_admin.models.paging_service_bundle import PagingServiceBundle
from service_registry_python_client_admin.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = service_registry_python_client_admin.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = service_registry_python_client_admin.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with service_registry_python_client_admin.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = service_registry_python_client_admin.ServiceAdminApi(api_client)
    keyword = 'keyword_example' # str | Keyword to refine the search (optional)
    var_from = '0' # str | Starting index in the result set (optional) (default to '0')
    quantity = '10' # str | Quantity to be fetched (optional) (default to '10')
    sort = 'sort_example' # str | Field to use for sorting (optional)
    order = asc # str | Order of results (optional) (default to asc)
    catalogue = 'catalogue_example' # str | Catalogue ID (optional)

    try:
        api_response = api_instance.get_all_bundles(keyword=keyword, var_from=var_from, quantity=quantity, sort=sort, order=order, catalogue=catalogue)
        print("The response of ServiceAdminApi->get_all_bundles:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling ServiceAdminApi->get_all_bundles: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **keyword** | **str**| Keyword to refine the search | [optional] 
 **var_from** | **str**| Starting index in the result set | [optional] [default to &#39;0&#39;]
 **quantity** | **str**| Quantity to be fetched | [optional] [default to &#39;10&#39;]
 **sort** | **str**| Field to use for sorting | [optional] 
 **order** | **str**| Order of results | [optional] [default to asc]
 **catalogue** | **str**| Catalogue ID | [optional] 

### Return type

[**PagingServiceBundle**](PagingServiceBundle.md)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

### HTTP response details

| Status code | Description | Response headers |
|-------------|-------------|------------------|
**200** | OK |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **get_all_services_for_admin_page**
> PagingServiceBundle get_all_services_for_admin_page(suspended=suspended, keyword=keyword, var_from=var_from, quantity=quantity, sort=sort, order=order, catalogue=catalogue)

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import service_registry_python_client_admin
from service_registry_python_client_admin.models.paging_service_bundle import PagingServiceBundle
from service_registry_python_client_admin.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = service_registry_python_client_admin.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = service_registry_python_client_admin.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with service_registry_python_client_admin.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = service_registry_python_client_admin.ServiceAdminApi(api_client)
    suspended = False # bool | Suspended (optional) (default to False)
    keyword = 'keyword_example' # str | Keyword to refine the search (optional)
    var_from = '0' # str | Starting index in the result set (optional) (default to '0')
    quantity = '10' # str | Quantity to be fetched (optional) (default to '10')
    sort = 'sort_example' # str | Field to use for sorting (optional)
    order = asc # str | Order of results (optional) (default to asc)
    catalogue = 'catalogue_example' # str | Catalogue ID (optional)

    try:
        api_response = api_instance.get_all_services_for_admin_page(suspended=suspended, keyword=keyword, var_from=var_from, quantity=quantity, sort=sort, order=order, catalogue=catalogue)
        print("The response of ServiceAdminApi->get_all_services_for_admin_page:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling ServiceAdminApi->get_all_services_for_admin_page: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **suspended** | **bool**| Suspended | [optional] [default to False]
 **keyword** | **str**| Keyword to refine the search | [optional] 
 **var_from** | **str**| Starting index in the result set | [optional] [default to &#39;0&#39;]
 **quantity** | **str**| Quantity to be fetched | [optional] [default to &#39;10&#39;]
 **sort** | **str**| Field to use for sorting | [optional] 
 **order** | **str**| Order of results | [optional] [default to asc]
 **catalogue** | **str**| Catalogue ID | [optional] 

### Return type

[**PagingServiceBundle**](PagingServiceBundle.md)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

### HTTP response details

| Status code | Description | Response headers |
|-------------|-------------|------------------|
**200** | OK |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **get_random_resources1**
> PagingServiceBundle get_random_resources1(quantity=quantity)

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import service_registry_python_client_admin
from service_registry_python_client_admin.models.paging_service_bundle import PagingServiceBundle
from service_registry_python_client_admin.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = service_registry_python_client_admin.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = service_registry_python_client_admin.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with service_registry_python_client_admin.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = service_registry_python_client_admin.ServiceAdminApi(api_client)
    quantity = 'quantity_example' # str | Quantity to be fetched (optional)

    try:
        api_response = api_instance.get_random_resources1(quantity=quantity)
        print("The response of ServiceAdminApi->get_random_resources1:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling ServiceAdminApi->get_random_resources1: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **quantity** | **str**| Quantity to be fetched | [optional] 

### Return type

[**PagingServiceBundle**](PagingServiceBundle.md)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

### HTTP response details

| Status code | Description | Response headers |
|-------------|-------------|------------------|
**200** | OK |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **pending_templates1**
> BrowsingService pending_templates1()

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import service_registry_python_client_admin
from service_registry_python_client_admin.models.browsing_service import BrowsingService
from service_registry_python_client_admin.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = service_registry_python_client_admin.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = service_registry_python_client_admin.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with service_registry_python_client_admin.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = service_registry_python_client_admin.ServiceAdminApi(api_client)

    try:
        api_response = api_instance.pending_templates1()
        print("The response of ServiceAdminApi->pending_templates1:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling ServiceAdminApi->pending_templates1: %s\n" % e)
```



### Parameters

This endpoint does not need any parameter.

### Return type

[**BrowsingService**](BrowsingService.md)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

### HTTP response details

| Status code | Description | Response headers |
|-------------|-------------|------------------|
**200** | OK |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **send_email_notifications_to_providers_with_outdated_resources1**
> send_email_notifications_to_providers_with_outdated_resources1(prefix, suffix)

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import service_registry_python_client_admin
from service_registry_python_client_admin.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = service_registry_python_client_admin.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = service_registry_python_client_admin.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with service_registry_python_client_admin.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = service_registry_python_client_admin.ServiceAdminApi(api_client)
    prefix = 'prefix_example' # str | The left part of the ID before the '/'
    suffix = 'suffix_example' # str | The right part of the ID after the '/'

    try:
        api_instance.send_email_notifications_to_providers_with_outdated_resources1(prefix, suffix)
    except Exception as e:
        print("Exception when calling ServiceAdminApi->send_email_notifications_to_providers_with_outdated_resources1: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **prefix** | **str**| The left part of the ID before the &#39;/&#39; | 
 **suffix** | **str**| The right part of the ID after the &#39;/&#39; | 

### Return type

void (empty response body)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: Not defined

### HTTP response details

| Status code | Description | Response headers |
|-------------|-------------|------------------|
**200** | OK |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **suspend_service**
> ServiceBundle suspend_service(service_id, catalogue_id, suspend)

Suspends a specific Service.

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import service_registry_python_client_admin
from service_registry_python_client_admin.models.service_bundle import ServiceBundle
from service_registry_python_client_admin.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = service_registry_python_client_admin.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = service_registry_python_client_admin.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with service_registry_python_client_admin.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = service_registry_python_client_admin.ServiceAdminApi(api_client)
    service_id = 'service_id_example' # str | 
    catalogue_id = 'catalogue_id_example' # str | 
    suspend = True # bool | 

    try:
        # Suspends a specific Service.
        api_response = api_instance.suspend_service(service_id, catalogue_id, suspend)
        print("The response of ServiceAdminApi->suspend_service:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling ServiceAdminApi->suspend_service: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **service_id** | **str**|  | 
 **catalogue_id** | **str**|  | 
 **suspend** | **bool**|  | 

### Return type

[**ServiceBundle**](ServiceBundle.md)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

### HTTP response details

| Status code | Description | Response headers |
|-------------|-------------|------------------|
**200** | OK |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **update_bundle**
> ServiceBundle update_bundle(service_bundle)

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import service_registry_python_client_admin
from service_registry_python_client_admin.models.service_bundle import ServiceBundle
from service_registry_python_client_admin.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = service_registry_python_client_admin.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = service_registry_python_client_admin.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with service_registry_python_client_admin.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = service_registry_python_client_admin.ServiceAdminApi(api_client)
    service_bundle = service_registry_python_client_admin.ServiceBundle() # ServiceBundle | 

    try:
        api_response = api_instance.update_bundle(service_bundle)
        print("The response of ServiceAdminApi->update_bundle:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling ServiceAdminApi->update_bundle: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **service_bundle** | [**ServiceBundle**](ServiceBundle.md)|  | 

### Return type

[**ServiceBundle**](ServiceBundle.md)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details

| Status code | Description | Response headers |
|-------------|-------------|------------------|
**200** | OK |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **verify_resource**
> ServiceBundle verify_resource(prefix, suffix, active=active, status=status)

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import service_registry_python_client_admin
from service_registry_python_client_admin.models.service_bundle import ServiceBundle
from service_registry_python_client_admin.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = service_registry_python_client_admin.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = service_registry_python_client_admin.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with service_registry_python_client_admin.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = service_registry_python_client_admin.ServiceAdminApi(api_client)
    prefix = 'prefix_example' # str | The left part of the ID before the '/'
    suffix = 'suffix_example' # str | The right part of the ID after the '/'
    active = True # bool |  (optional)
    status = 'status_example' # str |  (optional)

    try:
        api_response = api_instance.verify_resource(prefix, suffix, active=active, status=status)
        print("The response of ServiceAdminApi->verify_resource:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling ServiceAdminApi->verify_resource: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **prefix** | **str**| The left part of the ID before the &#39;/&#39; | 
 **suffix** | **str**| The right part of the ID after the &#39;/&#39; | 
 **active** | **bool**|  | [optional] 
 **status** | **str**|  | [optional] 

### Return type

[**ServiceBundle**](ServiceBundle.md)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

### HTTP response details

| Status code | Description | Response headers |
|-------------|-------------|------------------|
**200** | OK |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

