package org.openapitools.client.api;

import org.openapitools.client.ApiClient;

import org.openapitools.client.model.BrowsingService;
import org.openapitools.client.model.BrowsingServiceBundle;
import org.openapitools.client.model.PagingLoggingInfo;
import org.openapitools.client.model.PagingObject;
import org.openapitools.client.model.PagingService;
import org.openapitools.client.model.PagingServiceBundle;
import org.openapitools.client.model.Service;
import org.openapitools.client.model.ServiceBundle;

import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Arrays;
import java.util.stream.Collectors;

import org.springframework.core.io.FileSystemResource;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.reactive.function.client.WebClient.ResponseSpec;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import reactor.core.publisher.Mono;
import reactor.core.publisher.Flux;

@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", date = "2025-09-01T13:26:26.037199596+03:00[Europe/Athens]", comments = "Generator version: 7.14.0")
public class ServiceApi {
    private ApiClient apiClient;

    public ServiceApi() {
        this(new ApiClient());
    }

    public ServiceApi(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    public ApiClient getApiClient() {
        return apiClient;
    }

    public void setApiClient(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    
    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param serviceBundle The serviceBundle parameter
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    private ResponseSpec addBulk2RequestCreation(@javax.annotation.Nonnull List<ServiceBundle> serviceBundle) throws WebClientResponseException {
        Object postBody = serviceBundle;
        // verify the required parameter 'serviceBundle' is set
        if (serviceBundle == null) {
            throw new WebClientResponseException("Missing the required parameter 'serviceBundle' when calling addBulk2", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // create path and map variables
        final Map<String, Object> pathParams = new HashMap<String, Object>();

        final MultiValueMap<String, String> queryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders headerParams = new HttpHeaders();
        final MultiValueMap<String, String> cookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> formParams = new LinkedMultiValueMap<String, Object>();

        final String[] localVarAccepts = { };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { 
            "application/json"
        };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-key" };

        ParameterizedTypeReference<Void> localVarReturnType = new ParameterizedTypeReference<Void>() {};
        return apiClient.invokeAPI("/service/addBulk", HttpMethod.POST, pathParams, queryParams, postBody, headerParams, cookieParams, formParams, localVarAccept, localVarContentType, localVarAuthNames, localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param serviceBundle The serviceBundle parameter
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<Void> addBulk2(@javax.annotation.Nonnull List<ServiceBundle> serviceBundle) throws WebClientResponseException {
        ParameterizedTypeReference<Void> localVarReturnType = new ParameterizedTypeReference<Void>() {};
        return addBulk2RequestCreation(serviceBundle).bodyToMono(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param serviceBundle The serviceBundle parameter
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<ResponseEntity<Void>> addBulk2WithHttpInfo(@javax.annotation.Nonnull List<ServiceBundle> serviceBundle) throws WebClientResponseException {
        ParameterizedTypeReference<Void> localVarReturnType = new ParameterizedTypeReference<Void>() {};
        return addBulk2RequestCreation(serviceBundle).toEntity(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param serviceBundle The serviceBundle parameter
     * @return ResponseSpec
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public ResponseSpec addBulk2WithResponseSpec(@javax.annotation.Nonnull List<ServiceBundle> serviceBundle) throws WebClientResponseException {
        return addBulk2RequestCreation(serviceBundle);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param serviceBundle The serviceBundle parameter
     * @return ServiceBundle
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    private ResponseSpec addBundleRequestCreation(@javax.annotation.Nonnull ServiceBundle serviceBundle) throws WebClientResponseException {
        Object postBody = serviceBundle;
        // verify the required parameter 'serviceBundle' is set
        if (serviceBundle == null) {
            throw new WebClientResponseException("Missing the required parameter 'serviceBundle' when calling addBundle", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // create path and map variables
        final Map<String, Object> pathParams = new HashMap<String, Object>();

        final MultiValueMap<String, String> queryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders headerParams = new HttpHeaders();
        final MultiValueMap<String, String> cookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> formParams = new LinkedMultiValueMap<String, Object>();

        final String[] localVarAccepts = { 
            "application/json"
        };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { 
            "application/json"
        };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-key" };

        ParameterizedTypeReference<ServiceBundle> localVarReturnType = new ParameterizedTypeReference<ServiceBundle>() {};
        return apiClient.invokeAPI("/service/bundle", HttpMethod.POST, pathParams, queryParams, postBody, headerParams, cookieParams, formParams, localVarAccept, localVarContentType, localVarAuthNames, localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param serviceBundle The serviceBundle parameter
     * @return ServiceBundle
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<ServiceBundle> addBundle(@javax.annotation.Nonnull ServiceBundle serviceBundle) throws WebClientResponseException {
        ParameterizedTypeReference<ServiceBundle> localVarReturnType = new ParameterizedTypeReference<ServiceBundle>() {};
        return addBundleRequestCreation(serviceBundle).bodyToMono(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param serviceBundle The serviceBundle parameter
     * @return ResponseEntity&lt;ServiceBundle&gt;
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<ResponseEntity<ServiceBundle>> addBundleWithHttpInfo(@javax.annotation.Nonnull ServiceBundle serviceBundle) throws WebClientResponseException {
        ParameterizedTypeReference<ServiceBundle> localVarReturnType = new ParameterizedTypeReference<ServiceBundle>() {};
        return addBundleRequestCreation(serviceBundle).toEntity(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param serviceBundle The serviceBundle parameter
     * @return ResponseSpec
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public ResponseSpec addBundleWithResponseSpec(@javax.annotation.Nonnull ServiceBundle serviceBundle) throws WebClientResponseException {
        return addBundleRequestCreation(serviceBundle);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param service The service parameter
     * @return Service
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    private ResponseSpec addDraftServiceRequestCreation(@javax.annotation.Nonnull Service service) throws WebClientResponseException {
        Object postBody = service;
        // verify the required parameter 'service' is set
        if (service == null) {
            throw new WebClientResponseException("Missing the required parameter 'service' when calling addDraftService", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // create path and map variables
        final Map<String, Object> pathParams = new HashMap<String, Object>();

        final MultiValueMap<String, String> queryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders headerParams = new HttpHeaders();
        final MultiValueMap<String, String> cookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> formParams = new LinkedMultiValueMap<String, Object>();

        final String[] localVarAccepts = { 
            "application/json"
        };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { 
            "application/json"
        };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-key" };

        ParameterizedTypeReference<Service> localVarReturnType = new ParameterizedTypeReference<Service>() {};
        return apiClient.invokeAPI("/service/draft", HttpMethod.POST, pathParams, queryParams, postBody, headerParams, cookieParams, formParams, localVarAccept, localVarContentType, localVarAuthNames, localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param service The service parameter
     * @return Service
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<Service> addDraftService(@javax.annotation.Nonnull Service service) throws WebClientResponseException {
        ParameterizedTypeReference<Service> localVarReturnType = new ParameterizedTypeReference<Service>() {};
        return addDraftServiceRequestCreation(service).bodyToMono(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param service The service parameter
     * @return ResponseEntity&lt;Service&gt;
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<ResponseEntity<Service>> addDraftServiceWithHttpInfo(@javax.annotation.Nonnull Service service) throws WebClientResponseException {
        ParameterizedTypeReference<Service> localVarReturnType = new ParameterizedTypeReference<Service>() {};
        return addDraftServiceRequestCreation(service).toEntity(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param service The service parameter
     * @return ResponseSpec
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public ResponseSpec addDraftServiceWithResponseSpec(@javax.annotation.Nonnull Service service) throws WebClientResponseException {
        return addDraftServiceRequestCreation(service);
    }

    /**
     * Creates a new Resource.
     * 
     * <p><b>200</b> - OK
     * @param service The service parameter
     * @return Service
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    private ResponseSpec addServiceRequestCreation(@javax.annotation.Nonnull Service service) throws WebClientResponseException {
        Object postBody = service;
        // verify the required parameter 'service' is set
        if (service == null) {
            throw new WebClientResponseException("Missing the required parameter 'service' when calling addService", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // create path and map variables
        final Map<String, Object> pathParams = new HashMap<String, Object>();

        final MultiValueMap<String, String> queryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders headerParams = new HttpHeaders();
        final MultiValueMap<String, String> cookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> formParams = new LinkedMultiValueMap<String, Object>();

        final String[] localVarAccepts = { 
            "application/json"
        };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { 
            "application/json"
        };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-key" };

        ParameterizedTypeReference<Service> localVarReturnType = new ParameterizedTypeReference<Service>() {};
        return apiClient.invokeAPI("/service", HttpMethod.POST, pathParams, queryParams, postBody, headerParams, cookieParams, formParams, localVarAccept, localVarContentType, localVarAuthNames, localVarReturnType);
    }

    /**
     * Creates a new Resource.
     * 
     * <p><b>200</b> - OK
     * @param service The service parameter
     * @return Service
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<Service> addService(@javax.annotation.Nonnull Service service) throws WebClientResponseException {
        ParameterizedTypeReference<Service> localVarReturnType = new ParameterizedTypeReference<Service>() {};
        return addServiceRequestCreation(service).bodyToMono(localVarReturnType);
    }

    /**
     * Creates a new Resource.
     * 
     * <p><b>200</b> - OK
     * @param service The service parameter
     * @return ResponseEntity&lt;Service&gt;
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<ResponseEntity<Service>> addServiceWithHttpInfo(@javax.annotation.Nonnull Service service) throws WebClientResponseException {
        ParameterizedTypeReference<Service> localVarReturnType = new ParameterizedTypeReference<Service>() {};
        return addServiceRequestCreation(service).toEntity(localVarReturnType);
    }

    /**
     * Creates a new Resource.
     * 
     * <p><b>200</b> - OK
     * @param service The service parameter
     * @return ResponseSpec
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public ResponseSpec addServiceWithResponseSpec(@javax.annotation.Nonnull Service service) throws WebClientResponseException {
        return addServiceRequestCreation(service);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @param catalogueId The catalogueId parameter
     * @param actionType The actionType parameter
     * @param comment The comment parameter
     * @return ServiceBundle
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    private ResponseSpec auditServiceRequestCreation(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix, @javax.annotation.Nonnull String catalogueId, @javax.annotation.Nonnull String actionType, @javax.annotation.Nullable String comment) throws WebClientResponseException {
        Object postBody = null;
        // verify the required parameter 'prefix' is set
        if (prefix == null) {
            throw new WebClientResponseException("Missing the required parameter 'prefix' when calling auditService", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // verify the required parameter 'suffix' is set
        if (suffix == null) {
            throw new WebClientResponseException("Missing the required parameter 'suffix' when calling auditService", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // verify the required parameter 'catalogueId' is set
        if (catalogueId == null) {
            throw new WebClientResponseException("Missing the required parameter 'catalogueId' when calling auditService", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // verify the required parameter 'actionType' is set
        if (actionType == null) {
            throw new WebClientResponseException("Missing the required parameter 'actionType' when calling auditService", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // create path and map variables
        final Map<String, Object> pathParams = new HashMap<String, Object>();

        pathParams.put("prefix", prefix);
        pathParams.put("suffix", suffix);

        final MultiValueMap<String, String> queryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders headerParams = new HttpHeaders();
        final MultiValueMap<String, String> cookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> formParams = new LinkedMultiValueMap<String, Object>();

        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "catalogueId", catalogueId));
        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "comment", comment));
        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "actionType", actionType));
        
        final String[] localVarAccepts = { 
            "application/json"
        };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-key" };

        ParameterizedTypeReference<ServiceBundle> localVarReturnType = new ParameterizedTypeReference<ServiceBundle>() {};
        return apiClient.invokeAPI("/service/auditResource/{prefix}/{suffix}", HttpMethod.PATCH, pathParams, queryParams, postBody, headerParams, cookieParams, formParams, localVarAccept, localVarContentType, localVarAuthNames, localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @param catalogueId The catalogueId parameter
     * @param actionType The actionType parameter
     * @param comment The comment parameter
     * @return ServiceBundle
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<ServiceBundle> auditService(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix, @javax.annotation.Nonnull String catalogueId, @javax.annotation.Nonnull String actionType, @javax.annotation.Nullable String comment) throws WebClientResponseException {
        ParameterizedTypeReference<ServiceBundle> localVarReturnType = new ParameterizedTypeReference<ServiceBundle>() {};
        return auditServiceRequestCreation(prefix, suffix, catalogueId, actionType, comment).bodyToMono(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @param catalogueId The catalogueId parameter
     * @param actionType The actionType parameter
     * @param comment The comment parameter
     * @return ResponseEntity&lt;ServiceBundle&gt;
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<ResponseEntity<ServiceBundle>> auditServiceWithHttpInfo(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix, @javax.annotation.Nonnull String catalogueId, @javax.annotation.Nonnull String actionType, @javax.annotation.Nullable String comment) throws WebClientResponseException {
        ParameterizedTypeReference<ServiceBundle> localVarReturnType = new ParameterizedTypeReference<ServiceBundle>() {};
        return auditServiceRequestCreation(prefix, suffix, catalogueId, actionType, comment).toEntity(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @param catalogueId The catalogueId parameter
     * @param actionType The actionType parameter
     * @param comment The comment parameter
     * @return ResponseSpec
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public ResponseSpec auditServiceWithResponseSpec(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix, @javax.annotation.Nonnull String catalogueId, @javax.annotation.Nonnull String actionType, @javax.annotation.Nullable String comment) throws WebClientResponseException {
        return auditServiceRequestCreation(prefix, suffix, catalogueId, actionType, comment);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param resourceId The resourceId parameter
     * @param newProvider The newProvider parameter
     * @param comment The comment parameter
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    private ResponseSpec changeProvider1RequestCreation(@javax.annotation.Nonnull String resourceId, @javax.annotation.Nonnull String newProvider, @javax.annotation.Nullable String comment) throws WebClientResponseException {
        Object postBody = null;
        // verify the required parameter 'resourceId' is set
        if (resourceId == null) {
            throw new WebClientResponseException("Missing the required parameter 'resourceId' when calling changeProvider1", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // verify the required parameter 'newProvider' is set
        if (newProvider == null) {
            throw new WebClientResponseException("Missing the required parameter 'newProvider' when calling changeProvider1", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // create path and map variables
        final Map<String, Object> pathParams = new HashMap<String, Object>();

        final MultiValueMap<String, String> queryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders headerParams = new HttpHeaders();
        final MultiValueMap<String, String> cookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> formParams = new LinkedMultiValueMap<String, Object>();

        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "resourceId", resourceId));
        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "newProvider", newProvider));
        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "comment", comment));
        
        final String[] localVarAccepts = { };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-key" };

        ParameterizedTypeReference<Void> localVarReturnType = new ParameterizedTypeReference<Void>() {};
        return apiClient.invokeAPI("/service/changeProvider", HttpMethod.POST, pathParams, queryParams, postBody, headerParams, cookieParams, formParams, localVarAccept, localVarContentType, localVarAuthNames, localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param resourceId The resourceId parameter
     * @param newProvider The newProvider parameter
     * @param comment The comment parameter
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<Void> changeProvider1(@javax.annotation.Nonnull String resourceId, @javax.annotation.Nonnull String newProvider, @javax.annotation.Nullable String comment) throws WebClientResponseException {
        ParameterizedTypeReference<Void> localVarReturnType = new ParameterizedTypeReference<Void>() {};
        return changeProvider1RequestCreation(resourceId, newProvider, comment).bodyToMono(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param resourceId The resourceId parameter
     * @param newProvider The newProvider parameter
     * @param comment The comment parameter
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<ResponseEntity<Void>> changeProvider1WithHttpInfo(@javax.annotation.Nonnull String resourceId, @javax.annotation.Nonnull String newProvider, @javax.annotation.Nullable String comment) throws WebClientResponseException {
        ParameterizedTypeReference<Void> localVarReturnType = new ParameterizedTypeReference<Void>() {};
        return changeProvider1RequestCreation(resourceId, newProvider, comment).toEntity(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param resourceId The resourceId parameter
     * @param newProvider The newProvider parameter
     * @param comment The comment parameter
     * @return ResponseSpec
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public ResponseSpec changeProvider1WithResponseSpec(@javax.annotation.Nonnull String resourceId, @javax.annotation.Nonnull String newProvider, @javax.annotation.Nullable String comment) throws WebClientResponseException {
        return changeProvider1RequestCreation(resourceId, newProvider, comment);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @param catalogueId The catalogueId parameter
     * @return ServiceBundle
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    private ResponseSpec delete2RequestCreation(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix, @javax.annotation.Nullable String catalogueId) throws WebClientResponseException {
        Object postBody = null;
        // verify the required parameter 'prefix' is set
        if (prefix == null) {
            throw new WebClientResponseException("Missing the required parameter 'prefix' when calling delete2", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // verify the required parameter 'suffix' is set
        if (suffix == null) {
            throw new WebClientResponseException("Missing the required parameter 'suffix' when calling delete2", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // create path and map variables
        final Map<String, Object> pathParams = new HashMap<String, Object>();

        pathParams.put("prefix", prefix);
        pathParams.put("suffix", suffix);

        final MultiValueMap<String, String> queryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders headerParams = new HttpHeaders();
        final MultiValueMap<String, String> cookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> formParams = new LinkedMultiValueMap<String, Object>();

        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "catalogue_id", catalogueId));
        
        final String[] localVarAccepts = { 
            "application/json"
        };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-key" };

        ParameterizedTypeReference<ServiceBundle> localVarReturnType = new ParameterizedTypeReference<ServiceBundle>() {};
        return apiClient.invokeAPI("/service/{prefix}/{suffix}", HttpMethod.DELETE, pathParams, queryParams, postBody, headerParams, cookieParams, formParams, localVarAccept, localVarContentType, localVarAuthNames, localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @param catalogueId The catalogueId parameter
     * @return ServiceBundle
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<ServiceBundle> delete2(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix, @javax.annotation.Nullable String catalogueId) throws WebClientResponseException {
        ParameterizedTypeReference<ServiceBundle> localVarReturnType = new ParameterizedTypeReference<ServiceBundle>() {};
        return delete2RequestCreation(prefix, suffix, catalogueId).bodyToMono(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @param catalogueId The catalogueId parameter
     * @return ResponseEntity&lt;ServiceBundle&gt;
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<ResponseEntity<ServiceBundle>> delete2WithHttpInfo(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix, @javax.annotation.Nullable String catalogueId) throws WebClientResponseException {
        ParameterizedTypeReference<ServiceBundle> localVarReturnType = new ParameterizedTypeReference<ServiceBundle>() {};
        return delete2RequestCreation(prefix, suffix, catalogueId).toEntity(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @param catalogueId The catalogueId parameter
     * @return ResponseSpec
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public ResponseSpec delete2WithResponseSpec(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix, @javax.annotation.Nullable String catalogueId) throws WebClientResponseException {
        return delete2RequestCreation(prefix, suffix, catalogueId);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @param catalogueId The catalogueId parameter
     * @return ServiceBundle
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    private ResponseSpec deleteBundleRequestCreation(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix, @javax.annotation.Nullable String catalogueId) throws WebClientResponseException {
        Object postBody = null;
        // verify the required parameter 'prefix' is set
        if (prefix == null) {
            throw new WebClientResponseException("Missing the required parameter 'prefix' when calling deleteBundle", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // verify the required parameter 'suffix' is set
        if (suffix == null) {
            throw new WebClientResponseException("Missing the required parameter 'suffix' when calling deleteBundle", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // create path and map variables
        final Map<String, Object> pathParams = new HashMap<String, Object>();

        pathParams.put("prefix", prefix);
        pathParams.put("suffix", suffix);

        final MultiValueMap<String, String> queryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders headerParams = new HttpHeaders();
        final MultiValueMap<String, String> cookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> formParams = new LinkedMultiValueMap<String, Object>();

        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "catalogue_id", catalogueId));
        
        final String[] localVarAccepts = { 
            "application/json"
        };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-key" };

        ParameterizedTypeReference<ServiceBundle> localVarReturnType = new ParameterizedTypeReference<ServiceBundle>() {};
        return apiClient.invokeAPI("/service/bundle/{prefix}/{suffix}", HttpMethod.DELETE, pathParams, queryParams, postBody, headerParams, cookieParams, formParams, localVarAccept, localVarContentType, localVarAuthNames, localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @param catalogueId The catalogueId parameter
     * @return ServiceBundle
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<ServiceBundle> deleteBundle(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix, @javax.annotation.Nullable String catalogueId) throws WebClientResponseException {
        ParameterizedTypeReference<ServiceBundle> localVarReturnType = new ParameterizedTypeReference<ServiceBundle>() {};
        return deleteBundleRequestCreation(prefix, suffix, catalogueId).bodyToMono(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @param catalogueId The catalogueId parameter
     * @return ResponseEntity&lt;ServiceBundle&gt;
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<ResponseEntity<ServiceBundle>> deleteBundleWithHttpInfo(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix, @javax.annotation.Nullable String catalogueId) throws WebClientResponseException {
        ParameterizedTypeReference<ServiceBundle> localVarReturnType = new ParameterizedTypeReference<ServiceBundle>() {};
        return deleteBundleRequestCreation(prefix, suffix, catalogueId).toEntity(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @param catalogueId The catalogueId parameter
     * @return ResponseSpec
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public ResponseSpec deleteBundleWithResponseSpec(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix, @javax.annotation.Nullable String catalogueId) throws WebClientResponseException {
        return deleteBundleRequestCreation(prefix, suffix, catalogueId);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @return Service
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    private ResponseSpec deleteDraftServiceRequestCreation(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix) throws WebClientResponseException {
        Object postBody = null;
        // verify the required parameter 'prefix' is set
        if (prefix == null) {
            throw new WebClientResponseException("Missing the required parameter 'prefix' when calling deleteDraftService", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // verify the required parameter 'suffix' is set
        if (suffix == null) {
            throw new WebClientResponseException("Missing the required parameter 'suffix' when calling deleteDraftService", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // create path and map variables
        final Map<String, Object> pathParams = new HashMap<String, Object>();

        pathParams.put("prefix", prefix);
        pathParams.put("suffix", suffix);

        final MultiValueMap<String, String> queryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders headerParams = new HttpHeaders();
        final MultiValueMap<String, String> cookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> formParams = new LinkedMultiValueMap<String, Object>();

        final String[] localVarAccepts = { 
            "application/json"
        };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-key" };

        ParameterizedTypeReference<Service> localVarReturnType = new ParameterizedTypeReference<Service>() {};
        return apiClient.invokeAPI("/service/draft/{prefix}/{suffix}", HttpMethod.DELETE, pathParams, queryParams, postBody, headerParams, cookieParams, formParams, localVarAccept, localVarContentType, localVarAuthNames, localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @return Service
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<Service> deleteDraftService(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix) throws WebClientResponseException {
        ParameterizedTypeReference<Service> localVarReturnType = new ParameterizedTypeReference<Service>() {};
        return deleteDraftServiceRequestCreation(prefix, suffix).bodyToMono(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @return ResponseEntity&lt;Service&gt;
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<ResponseEntity<Service>> deleteDraftServiceWithHttpInfo(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix) throws WebClientResponseException {
        ParameterizedTypeReference<Service> localVarReturnType = new ParameterizedTypeReference<Service>() {};
        return deleteDraftServiceRequestCreation(prefix, suffix).toEntity(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @return ResponseSpec
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public ResponseSpec deleteDraftServiceWithResponseSpec(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix) throws WebClientResponseException {
        return deleteDraftServiceRequestCreation(prefix, suffix);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param keyword Keyword to refine the search
     * @param from Starting index in the result set
     * @param quantity Quantity to be fetched
     * @param sort Field to use for sorting
     * @param order Order of results
     * @param catalogue Catalogue ID
     * @return PagingServiceBundle
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    private ResponseSpec getAllBundlesRequestCreation(@javax.annotation.Nullable String keyword, @javax.annotation.Nullable String from, @javax.annotation.Nullable String quantity, @javax.annotation.Nullable String sort, @javax.annotation.Nullable String order, @javax.annotation.Nullable String catalogue) throws WebClientResponseException {
        Object postBody = null;
        // create path and map variables
        final Map<String, Object> pathParams = new HashMap<String, Object>();

        final MultiValueMap<String, String> queryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders headerParams = new HttpHeaders();
        final MultiValueMap<String, String> cookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> formParams = new LinkedMultiValueMap<String, Object>();

        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "keyword", keyword));
        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "from", from));
        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "quantity", quantity));
        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "sort", sort));
        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "order", order));
        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "catalogue", catalogue));
        
        final String[] localVarAccepts = { 
            "application/json"
        };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-key" };

        ParameterizedTypeReference<PagingServiceBundle> localVarReturnType = new ParameterizedTypeReference<PagingServiceBundle>() {};
        return apiClient.invokeAPI("/service/bundle/all", HttpMethod.GET, pathParams, queryParams, postBody, headerParams, cookieParams, formParams, localVarAccept, localVarContentType, localVarAuthNames, localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param keyword Keyword to refine the search
     * @param from Starting index in the result set
     * @param quantity Quantity to be fetched
     * @param sort Field to use for sorting
     * @param order Order of results
     * @param catalogue Catalogue ID
     * @return PagingServiceBundle
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<PagingServiceBundle> getAllBundles(@javax.annotation.Nullable String keyword, @javax.annotation.Nullable String from, @javax.annotation.Nullable String quantity, @javax.annotation.Nullable String sort, @javax.annotation.Nullable String order, @javax.annotation.Nullable String catalogue) throws WebClientResponseException {
        ParameterizedTypeReference<PagingServiceBundle> localVarReturnType = new ParameterizedTypeReference<PagingServiceBundle>() {};
        return getAllBundlesRequestCreation(keyword, from, quantity, sort, order, catalogue).bodyToMono(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param keyword Keyword to refine the search
     * @param from Starting index in the result set
     * @param quantity Quantity to be fetched
     * @param sort Field to use for sorting
     * @param order Order of results
     * @param catalogue Catalogue ID
     * @return ResponseEntity&lt;PagingServiceBundle&gt;
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<ResponseEntity<PagingServiceBundle>> getAllBundlesWithHttpInfo(@javax.annotation.Nullable String keyword, @javax.annotation.Nullable String from, @javax.annotation.Nullable String quantity, @javax.annotation.Nullable String sort, @javax.annotation.Nullable String order, @javax.annotation.Nullable String catalogue) throws WebClientResponseException {
        ParameterizedTypeReference<PagingServiceBundle> localVarReturnType = new ParameterizedTypeReference<PagingServiceBundle>() {};
        return getAllBundlesRequestCreation(keyword, from, quantity, sort, order, catalogue).toEntity(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param keyword Keyword to refine the search
     * @param from Starting index in the result set
     * @param quantity Quantity to be fetched
     * @param sort Field to use for sorting
     * @param order Order of results
     * @param catalogue Catalogue ID
     * @return ResponseSpec
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public ResponseSpec getAllBundlesWithResponseSpec(@javax.annotation.Nullable String keyword, @javax.annotation.Nullable String from, @javax.annotation.Nullable String quantity, @javax.annotation.Nullable String sort, @javax.annotation.Nullable String order, @javax.annotation.Nullable String catalogue) throws WebClientResponseException {
        return getAllBundlesRequestCreation(keyword, from, quantity, sort, order, catalogue);
    }

    /**
     * Filter a list of Resources based on a set of filters or get a list of all Resources in the Catalogue.
     * 
     * <p><b>200</b> - OK
     * @param suspended Suspended
     * @param keyword Keyword to refine the search
     * @param from Starting index in the result set
     * @param quantity Quantity to be fetched
     * @param sort Field to use for sorting
     * @param order Order of results
     * @param catalogue Catalogue ID
     * @return PagingService
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    private ResponseSpec getAllServicesRequestCreation(@javax.annotation.Nullable Boolean suspended, @javax.annotation.Nullable String keyword, @javax.annotation.Nullable String from, @javax.annotation.Nullable String quantity, @javax.annotation.Nullable String sort, @javax.annotation.Nullable String order, @javax.annotation.Nullable String catalogue) throws WebClientResponseException {
        Object postBody = null;
        // create path and map variables
        final Map<String, Object> pathParams = new HashMap<String, Object>();

        final MultiValueMap<String, String> queryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders headerParams = new HttpHeaders();
        final MultiValueMap<String, String> cookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> formParams = new LinkedMultiValueMap<String, Object>();

        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "suspended", suspended));
        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "keyword", keyword));
        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "from", from));
        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "quantity", quantity));
        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "sort", sort));
        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "order", order));
        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "catalogue", catalogue));
        
        final String[] localVarAccepts = { 
            "application/json"
        };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-key" };

        ParameterizedTypeReference<PagingService> localVarReturnType = new ParameterizedTypeReference<PagingService>() {};
        return apiClient.invokeAPI("/service/all", HttpMethod.GET, pathParams, queryParams, postBody, headerParams, cookieParams, formParams, localVarAccept, localVarContentType, localVarAuthNames, localVarReturnType);
    }

    /**
     * Filter a list of Resources based on a set of filters or get a list of all Resources in the Catalogue.
     * 
     * <p><b>200</b> - OK
     * @param suspended Suspended
     * @param keyword Keyword to refine the search
     * @param from Starting index in the result set
     * @param quantity Quantity to be fetched
     * @param sort Field to use for sorting
     * @param order Order of results
     * @param catalogue Catalogue ID
     * @return PagingService
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<PagingService> getAllServices(@javax.annotation.Nullable Boolean suspended, @javax.annotation.Nullable String keyword, @javax.annotation.Nullable String from, @javax.annotation.Nullable String quantity, @javax.annotation.Nullable String sort, @javax.annotation.Nullable String order, @javax.annotation.Nullable String catalogue) throws WebClientResponseException {
        ParameterizedTypeReference<PagingService> localVarReturnType = new ParameterizedTypeReference<PagingService>() {};
        return getAllServicesRequestCreation(suspended, keyword, from, quantity, sort, order, catalogue).bodyToMono(localVarReturnType);
    }

    /**
     * Filter a list of Resources based on a set of filters or get a list of all Resources in the Catalogue.
     * 
     * <p><b>200</b> - OK
     * @param suspended Suspended
     * @param keyword Keyword to refine the search
     * @param from Starting index in the result set
     * @param quantity Quantity to be fetched
     * @param sort Field to use for sorting
     * @param order Order of results
     * @param catalogue Catalogue ID
     * @return ResponseEntity&lt;PagingService&gt;
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<ResponseEntity<PagingService>> getAllServicesWithHttpInfo(@javax.annotation.Nullable Boolean suspended, @javax.annotation.Nullable String keyword, @javax.annotation.Nullable String from, @javax.annotation.Nullable String quantity, @javax.annotation.Nullable String sort, @javax.annotation.Nullable String order, @javax.annotation.Nullable String catalogue) throws WebClientResponseException {
        ParameterizedTypeReference<PagingService> localVarReturnType = new ParameterizedTypeReference<PagingService>() {};
        return getAllServicesRequestCreation(suspended, keyword, from, quantity, sort, order, catalogue).toEntity(localVarReturnType);
    }

    /**
     * Filter a list of Resources based on a set of filters or get a list of all Resources in the Catalogue.
     * 
     * <p><b>200</b> - OK
     * @param suspended Suspended
     * @param keyword Keyword to refine the search
     * @param from Starting index in the result set
     * @param quantity Quantity to be fetched
     * @param sort Field to use for sorting
     * @param order Order of results
     * @param catalogue Catalogue ID
     * @return ResponseSpec
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public ResponseSpec getAllServicesWithResponseSpec(@javax.annotation.Nullable Boolean suspended, @javax.annotation.Nullable String keyword, @javax.annotation.Nullable String from, @javax.annotation.Nullable String quantity, @javax.annotation.Nullable String sort, @javax.annotation.Nullable String order, @javax.annotation.Nullable String catalogue) throws WebClientResponseException {
        return getAllServicesRequestCreation(suspended, keyword, from, quantity, sort, order, catalogue);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param suspended Suspended
     * @param keyword Keyword to refine the search
     * @param from Starting index in the result set
     * @param quantity Quantity to be fetched
     * @param sort Field to use for sorting
     * @param order Order of results
     * @param catalogue Catalogue ID
     * @return PagingServiceBundle
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    private ResponseSpec getAllServicesForAdminPageRequestCreation(@javax.annotation.Nullable Boolean suspended, @javax.annotation.Nullable String keyword, @javax.annotation.Nullable String from, @javax.annotation.Nullable String quantity, @javax.annotation.Nullable String sort, @javax.annotation.Nullable String order, @javax.annotation.Nullable String catalogue) throws WebClientResponseException {
        Object postBody = null;
        // create path and map variables
        final Map<String, Object> pathParams = new HashMap<String, Object>();

        final MultiValueMap<String, String> queryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders headerParams = new HttpHeaders();
        final MultiValueMap<String, String> cookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> formParams = new LinkedMultiValueMap<String, Object>();

        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "suspended", suspended));
        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "keyword", keyword));
        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "from", from));
        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "quantity", quantity));
        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "sort", sort));
        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "order", order));
        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "catalogue", catalogue));
        
        final String[] localVarAccepts = { 
            "application/json"
        };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-key" };

        ParameterizedTypeReference<PagingServiceBundle> localVarReturnType = new ParameterizedTypeReference<PagingServiceBundle>() {};
        return apiClient.invokeAPI("/service/adminPage/all", HttpMethod.GET, pathParams, queryParams, postBody, headerParams, cookieParams, formParams, localVarAccept, localVarContentType, localVarAuthNames, localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param suspended Suspended
     * @param keyword Keyword to refine the search
     * @param from Starting index in the result set
     * @param quantity Quantity to be fetched
     * @param sort Field to use for sorting
     * @param order Order of results
     * @param catalogue Catalogue ID
     * @return PagingServiceBundle
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<PagingServiceBundle> getAllServicesForAdminPage(@javax.annotation.Nullable Boolean suspended, @javax.annotation.Nullable String keyword, @javax.annotation.Nullable String from, @javax.annotation.Nullable String quantity, @javax.annotation.Nullable String sort, @javax.annotation.Nullable String order, @javax.annotation.Nullable String catalogue) throws WebClientResponseException {
        ParameterizedTypeReference<PagingServiceBundle> localVarReturnType = new ParameterizedTypeReference<PagingServiceBundle>() {};
        return getAllServicesForAdminPageRequestCreation(suspended, keyword, from, quantity, sort, order, catalogue).bodyToMono(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param suspended Suspended
     * @param keyword Keyword to refine the search
     * @param from Starting index in the result set
     * @param quantity Quantity to be fetched
     * @param sort Field to use for sorting
     * @param order Order of results
     * @param catalogue Catalogue ID
     * @return ResponseEntity&lt;PagingServiceBundle&gt;
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<ResponseEntity<PagingServiceBundle>> getAllServicesForAdminPageWithHttpInfo(@javax.annotation.Nullable Boolean suspended, @javax.annotation.Nullable String keyword, @javax.annotation.Nullable String from, @javax.annotation.Nullable String quantity, @javax.annotation.Nullable String sort, @javax.annotation.Nullable String order, @javax.annotation.Nullable String catalogue) throws WebClientResponseException {
        ParameterizedTypeReference<PagingServiceBundle> localVarReturnType = new ParameterizedTypeReference<PagingServiceBundle>() {};
        return getAllServicesForAdminPageRequestCreation(suspended, keyword, from, quantity, sort, order, catalogue).toEntity(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param suspended Suspended
     * @param keyword Keyword to refine the search
     * @param from Starting index in the result set
     * @param quantity Quantity to be fetched
     * @param sort Field to use for sorting
     * @param order Order of results
     * @param catalogue Catalogue ID
     * @return ResponseSpec
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public ResponseSpec getAllServicesForAdminPageWithResponseSpec(@javax.annotation.Nullable Boolean suspended, @javax.annotation.Nullable String keyword, @javax.annotation.Nullable String from, @javax.annotation.Nullable String quantity, @javax.annotation.Nullable String sort, @javax.annotation.Nullable String order, @javax.annotation.Nullable String catalogue) throws WebClientResponseException {
        return getAllServicesForAdminPageRequestCreation(suspended, keyword, from, quantity, sort, order, catalogue);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @param catalogueId The catalogueId parameter
     * @return ServiceBundle
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    private ResponseSpec getBundleRequestCreation(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix, @javax.annotation.Nullable String catalogueId) throws WebClientResponseException {
        Object postBody = null;
        // verify the required parameter 'prefix' is set
        if (prefix == null) {
            throw new WebClientResponseException("Missing the required parameter 'prefix' when calling getBundle", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // verify the required parameter 'suffix' is set
        if (suffix == null) {
            throw new WebClientResponseException("Missing the required parameter 'suffix' when calling getBundle", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // create path and map variables
        final Map<String, Object> pathParams = new HashMap<String, Object>();

        pathParams.put("prefix", prefix);
        pathParams.put("suffix", suffix);

        final MultiValueMap<String, String> queryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders headerParams = new HttpHeaders();
        final MultiValueMap<String, String> cookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> formParams = new LinkedMultiValueMap<String, Object>();

        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "catalogue_id", catalogueId));
        
        final String[] localVarAccepts = { 
            "application/json"
        };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-key" };

        ParameterizedTypeReference<ServiceBundle> localVarReturnType = new ParameterizedTypeReference<ServiceBundle>() {};
        return apiClient.invokeAPI("/service/bundle/{prefix}/{suffix}", HttpMethod.GET, pathParams, queryParams, postBody, headerParams, cookieParams, formParams, localVarAccept, localVarContentType, localVarAuthNames, localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @param catalogueId The catalogueId parameter
     * @return ServiceBundle
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<ServiceBundle> getBundle(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix, @javax.annotation.Nullable String catalogueId) throws WebClientResponseException {
        ParameterizedTypeReference<ServiceBundle> localVarReturnType = new ParameterizedTypeReference<ServiceBundle>() {};
        return getBundleRequestCreation(prefix, suffix, catalogueId).bodyToMono(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @param catalogueId The catalogueId parameter
     * @return ResponseEntity&lt;ServiceBundle&gt;
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<ResponseEntity<ServiceBundle>> getBundleWithHttpInfo(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix, @javax.annotation.Nullable String catalogueId) throws WebClientResponseException {
        ParameterizedTypeReference<ServiceBundle> localVarReturnType = new ParameterizedTypeReference<ServiceBundle>() {};
        return getBundleRequestCreation(prefix, suffix, catalogueId).toEntity(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @param catalogueId The catalogueId parameter
     * @return ResponseSpec
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public ResponseSpec getBundleWithResponseSpec(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix, @javax.annotation.Nullable String catalogueId) throws WebClientResponseException {
        return getBundleRequestCreation(prefix, suffix, catalogueId);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @return Service
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    private ResponseSpec getDraftServiceRequestCreation(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix) throws WebClientResponseException {
        Object postBody = null;
        // verify the required parameter 'prefix' is set
        if (prefix == null) {
            throw new WebClientResponseException("Missing the required parameter 'prefix' when calling getDraftService", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // verify the required parameter 'suffix' is set
        if (suffix == null) {
            throw new WebClientResponseException("Missing the required parameter 'suffix' when calling getDraftService", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // create path and map variables
        final Map<String, Object> pathParams = new HashMap<String, Object>();

        pathParams.put("prefix", prefix);
        pathParams.put("suffix", suffix);

        final MultiValueMap<String, String> queryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders headerParams = new HttpHeaders();
        final MultiValueMap<String, String> cookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> formParams = new LinkedMultiValueMap<String, Object>();

        final String[] localVarAccepts = { 
            "application/json"
        };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-key" };

        ParameterizedTypeReference<Service> localVarReturnType = new ParameterizedTypeReference<Service>() {};
        return apiClient.invokeAPI("/service/draft/{prefix}/{suffix}", HttpMethod.GET, pathParams, queryParams, postBody, headerParams, cookieParams, formParams, localVarAccept, localVarContentType, localVarAuthNames, localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @return Service
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<Service> getDraftService(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix) throws WebClientResponseException {
        ParameterizedTypeReference<Service> localVarReturnType = new ParameterizedTypeReference<Service>() {};
        return getDraftServiceRequestCreation(prefix, suffix).bodyToMono(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @return ResponseEntity&lt;Service&gt;
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<ResponseEntity<Service>> getDraftServiceWithHttpInfo(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix) throws WebClientResponseException {
        ParameterizedTypeReference<Service> localVarReturnType = new ParameterizedTypeReference<Service>() {};
        return getDraftServiceRequestCreation(prefix, suffix).toEntity(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @return ResponseSpec
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public ResponseSpec getDraftServiceWithResponseSpec(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix) throws WebClientResponseException {
        return getDraftServiceRequestCreation(prefix, suffix);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @param keyword Keyword to refine the search
     * @param from Starting index in the result set
     * @param quantity Quantity to be fetched
     * @param sort Field to use for sorting
     * @param order Order of results
     * @return BrowsingServiceBundle
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    private ResponseSpec getDraftServicesRequestCreation(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix, @javax.annotation.Nullable String keyword, @javax.annotation.Nullable String from, @javax.annotation.Nullable String quantity, @javax.annotation.Nullable String sort, @javax.annotation.Nullable String order) throws WebClientResponseException {
        Object postBody = null;
        // verify the required parameter 'prefix' is set
        if (prefix == null) {
            throw new WebClientResponseException("Missing the required parameter 'prefix' when calling getDraftServices", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // verify the required parameter 'suffix' is set
        if (suffix == null) {
            throw new WebClientResponseException("Missing the required parameter 'suffix' when calling getDraftServices", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // create path and map variables
        final Map<String, Object> pathParams = new HashMap<String, Object>();

        pathParams.put("prefix", prefix);
        pathParams.put("suffix", suffix);

        final MultiValueMap<String, String> queryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders headerParams = new HttpHeaders();
        final MultiValueMap<String, String> cookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> formParams = new LinkedMultiValueMap<String, Object>();

        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "keyword", keyword));
        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "from", from));
        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "quantity", quantity));
        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "sort", sort));
        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "order", order));
        
        final String[] localVarAccepts = { 
            "application/json"
        };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-key" };

        ParameterizedTypeReference<BrowsingServiceBundle> localVarReturnType = new ParameterizedTypeReference<BrowsingServiceBundle>() {};
        return apiClient.invokeAPI("/service/draft/byProvider/{prefix}/{suffix}", HttpMethod.GET, pathParams, queryParams, postBody, headerParams, cookieParams, formParams, localVarAccept, localVarContentType, localVarAuthNames, localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @param keyword Keyword to refine the search
     * @param from Starting index in the result set
     * @param quantity Quantity to be fetched
     * @param sort Field to use for sorting
     * @param order Order of results
     * @return BrowsingServiceBundle
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<BrowsingServiceBundle> getDraftServices(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix, @javax.annotation.Nullable String keyword, @javax.annotation.Nullable String from, @javax.annotation.Nullable String quantity, @javax.annotation.Nullable String sort, @javax.annotation.Nullable String order) throws WebClientResponseException {
        ParameterizedTypeReference<BrowsingServiceBundle> localVarReturnType = new ParameterizedTypeReference<BrowsingServiceBundle>() {};
        return getDraftServicesRequestCreation(prefix, suffix, keyword, from, quantity, sort, order).bodyToMono(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @param keyword Keyword to refine the search
     * @param from Starting index in the result set
     * @param quantity Quantity to be fetched
     * @param sort Field to use for sorting
     * @param order Order of results
     * @return ResponseEntity&lt;BrowsingServiceBundle&gt;
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<ResponseEntity<BrowsingServiceBundle>> getDraftServicesWithHttpInfo(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix, @javax.annotation.Nullable String keyword, @javax.annotation.Nullable String from, @javax.annotation.Nullable String quantity, @javax.annotation.Nullable String sort, @javax.annotation.Nullable String order) throws WebClientResponseException {
        ParameterizedTypeReference<BrowsingServiceBundle> localVarReturnType = new ParameterizedTypeReference<BrowsingServiceBundle>() {};
        return getDraftServicesRequestCreation(prefix, suffix, keyword, from, quantity, sort, order).toEntity(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @param keyword Keyword to refine the search
     * @param from Starting index in the result set
     * @param quantity Quantity to be fetched
     * @param sort Field to use for sorting
     * @param order Order of results
     * @return ResponseSpec
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public ResponseSpec getDraftServicesWithResponseSpec(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix, @javax.annotation.Nullable String keyword, @javax.annotation.Nullable String from, @javax.annotation.Nullable String quantity, @javax.annotation.Nullable String sort, @javax.annotation.Nullable String order) throws WebClientResponseException {
        return getDraftServicesRequestCreation(prefix, suffix, keyword, from, quantity, sort, order);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param keyword Keyword to refine the search
     * @param from Starting index in the result set
     * @param quantity Quantity to be fetched
     * @param sort Field to use for sorting
     * @param order Order of results
     * @param catalogue Catalogue ID
     * @return PagingService
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    private ResponseSpec getInactiveServicesRequestCreation(@javax.annotation.Nullable String keyword, @javax.annotation.Nullable String from, @javax.annotation.Nullable String quantity, @javax.annotation.Nullable String sort, @javax.annotation.Nullable String order, @javax.annotation.Nullable String catalogue) throws WebClientResponseException {
        Object postBody = null;
        // create path and map variables
        final Map<String, Object> pathParams = new HashMap<String, Object>();

        final MultiValueMap<String, String> queryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders headerParams = new HttpHeaders();
        final MultiValueMap<String, String> cookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> formParams = new LinkedMultiValueMap<String, Object>();

        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "keyword", keyword));
        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "from", from));
        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "quantity", quantity));
        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "sort", sort));
        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "order", order));
        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "catalogue", catalogue));
        
        final String[] localVarAccepts = { 
            "application/json"
        };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-key" };

        ParameterizedTypeReference<PagingService> localVarReturnType = new ParameterizedTypeReference<PagingService>() {};
        return apiClient.invokeAPI("/service/inactive/all", HttpMethod.GET, pathParams, queryParams, postBody, headerParams, cookieParams, formParams, localVarAccept, localVarContentType, localVarAuthNames, localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param keyword Keyword to refine the search
     * @param from Starting index in the result set
     * @param quantity Quantity to be fetched
     * @param sort Field to use for sorting
     * @param order Order of results
     * @param catalogue Catalogue ID
     * @return PagingService
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<PagingService> getInactiveServices(@javax.annotation.Nullable String keyword, @javax.annotation.Nullable String from, @javax.annotation.Nullable String quantity, @javax.annotation.Nullable String sort, @javax.annotation.Nullable String order, @javax.annotation.Nullable String catalogue) throws WebClientResponseException {
        ParameterizedTypeReference<PagingService> localVarReturnType = new ParameterizedTypeReference<PagingService>() {};
        return getInactiveServicesRequestCreation(keyword, from, quantity, sort, order, catalogue).bodyToMono(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param keyword Keyword to refine the search
     * @param from Starting index in the result set
     * @param quantity Quantity to be fetched
     * @param sort Field to use for sorting
     * @param order Order of results
     * @param catalogue Catalogue ID
     * @return ResponseEntity&lt;PagingService&gt;
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<ResponseEntity<PagingService>> getInactiveServicesWithHttpInfo(@javax.annotation.Nullable String keyword, @javax.annotation.Nullable String from, @javax.annotation.Nullable String quantity, @javax.annotation.Nullable String sort, @javax.annotation.Nullable String order, @javax.annotation.Nullable String catalogue) throws WebClientResponseException {
        ParameterizedTypeReference<PagingService> localVarReturnType = new ParameterizedTypeReference<PagingService>() {};
        return getInactiveServicesRequestCreation(keyword, from, quantity, sort, order, catalogue).toEntity(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param keyword Keyword to refine the search
     * @param from Starting index in the result set
     * @param quantity Quantity to be fetched
     * @param sort Field to use for sorting
     * @param order Order of results
     * @param catalogue Catalogue ID
     * @return ResponseSpec
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public ResponseSpec getInactiveServicesWithResponseSpec(@javax.annotation.Nullable String keyword, @javax.annotation.Nullable String from, @javax.annotation.Nullable String quantity, @javax.annotation.Nullable String sort, @javax.annotation.Nullable String order, @javax.annotation.Nullable String catalogue) throws WebClientResponseException {
        return getInactiveServicesRequestCreation(keyword, from, quantity, sort, order, catalogue);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @return List&lt;ServiceBundle&gt;
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    private ResponseSpec getMyDraftServicesRequestCreation() throws WebClientResponseException {
        Object postBody = null;
        // create path and map variables
        final Map<String, Object> pathParams = new HashMap<String, Object>();

        final MultiValueMap<String, String> queryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders headerParams = new HttpHeaders();
        final MultiValueMap<String, String> cookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> formParams = new LinkedMultiValueMap<String, Object>();

        final String[] localVarAccepts = { 
            "application/json"
        };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-key" };

        ParameterizedTypeReference<ServiceBundle> localVarReturnType = new ParameterizedTypeReference<ServiceBundle>() {};
        return apiClient.invokeAPI("/service/draft/getMyDraftServices", HttpMethod.GET, pathParams, queryParams, postBody, headerParams, cookieParams, formParams, localVarAccept, localVarContentType, localVarAuthNames, localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @return List&lt;ServiceBundle&gt;
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Flux<ServiceBundle> getMyDraftServices() throws WebClientResponseException {
        ParameterizedTypeReference<ServiceBundle> localVarReturnType = new ParameterizedTypeReference<ServiceBundle>() {};
        return getMyDraftServicesRequestCreation().bodyToFlux(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @return ResponseEntity&lt;List&lt;ServiceBundle&gt;&gt;
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<ResponseEntity<List<ServiceBundle>>> getMyDraftServicesWithHttpInfo() throws WebClientResponseException {
        ParameterizedTypeReference<ServiceBundle> localVarReturnType = new ParameterizedTypeReference<ServiceBundle>() {};
        return getMyDraftServicesRequestCreation().toEntityList(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @return ResponseSpec
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public ResponseSpec getMyDraftServicesWithResponseSpec() throws WebClientResponseException {
        return getMyDraftServicesRequestCreation();
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param params The params parameter
     * @param keyword Keyword to refine the search
     * @param from Starting index in the result set
     * @param quantity Quantity to be fetched
     * @param sort Field to use for sorting
     * @param order Order of results
     * @return BrowsingServiceBundle
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    private ResponseSpec getMyServicesRequestCreation(@javax.annotation.Nonnull MultiValueMapStringObject params, @javax.annotation.Nullable String keyword, @javax.annotation.Nullable String from, @javax.annotation.Nullable String quantity, @javax.annotation.Nullable String sort, @javax.annotation.Nullable String order) throws WebClientResponseException {
        Object postBody = null;
        // verify the required parameter 'params' is set
        if (params == null) {
            throw new WebClientResponseException("Missing the required parameter 'params' when calling getMyServices", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // create path and map variables
        final Map<String, Object> pathParams = new HashMap<String, Object>();

        final MultiValueMap<String, String> queryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders headerParams = new HttpHeaders();
        final MultiValueMap<String, String> cookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> formParams = new LinkedMultiValueMap<String, Object>();

        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "all", params.getAll()));
        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "empty", params.getEmpty()));
        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "keyword", keyword));
        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "from", from));
        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "quantity", quantity));
        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "sort", sort));
        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "order", order));
        
        final String[] localVarAccepts = { 
            "application/json"
        };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-key" };

        ParameterizedTypeReference<BrowsingServiceBundle> localVarReturnType = new ParameterizedTypeReference<BrowsingServiceBundle>() {};
        return apiClient.invokeAPI("/service/getMyServices", HttpMethod.GET, pathParams, queryParams, postBody, headerParams, cookieParams, formParams, localVarAccept, localVarContentType, localVarAuthNames, localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param params The params parameter
     * @param keyword Keyword to refine the search
     * @param from Starting index in the result set
     * @param quantity Quantity to be fetched
     * @param sort Field to use for sorting
     * @param order Order of results
     * @return BrowsingServiceBundle
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<BrowsingServiceBundle> getMyServices(@javax.annotation.Nonnull MultiValueMapStringObject params, @javax.annotation.Nullable String keyword, @javax.annotation.Nullable String from, @javax.annotation.Nullable String quantity, @javax.annotation.Nullable String sort, @javax.annotation.Nullable String order) throws WebClientResponseException {
        ParameterizedTypeReference<BrowsingServiceBundle> localVarReturnType = new ParameterizedTypeReference<BrowsingServiceBundle>() {};
        return getMyServicesRequestCreation(params, keyword, from, quantity, sort, order).bodyToMono(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param params The params parameter
     * @param keyword Keyword to refine the search
     * @param from Starting index in the result set
     * @param quantity Quantity to be fetched
     * @param sort Field to use for sorting
     * @param order Order of results
     * @return ResponseEntity&lt;BrowsingServiceBundle&gt;
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<ResponseEntity<BrowsingServiceBundle>> getMyServicesWithHttpInfo(@javax.annotation.Nonnull MultiValueMapStringObject params, @javax.annotation.Nullable String keyword, @javax.annotation.Nullable String from, @javax.annotation.Nullable String quantity, @javax.annotation.Nullable String sort, @javax.annotation.Nullable String order) throws WebClientResponseException {
        ParameterizedTypeReference<BrowsingServiceBundle> localVarReturnType = new ParameterizedTypeReference<BrowsingServiceBundle>() {};
        return getMyServicesRequestCreation(params, keyword, from, quantity, sort, order).toEntity(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param params The params parameter
     * @param keyword Keyword to refine the search
     * @param from Starting index in the result set
     * @param quantity Quantity to be fetched
     * @param sort Field to use for sorting
     * @param order Order of results
     * @return ResponseSpec
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public ResponseSpec getMyServicesWithResponseSpec(@javax.annotation.Nonnull MultiValueMapStringObject params, @javax.annotation.Nullable String keyword, @javax.annotation.Nullable String from, @javax.annotation.Nullable String quantity, @javax.annotation.Nullable String sort, @javax.annotation.Nullable String order) throws WebClientResponseException {
        return getMyServicesRequestCreation(params, keyword, from, quantity, sort, order);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param quantity Quantity to be fetched
     * @return PagingServiceBundle
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    private ResponseSpec getRandomResources1RequestCreation(@javax.annotation.Nullable String quantity) throws WebClientResponseException {
        Object postBody = null;
        // create path and map variables
        final Map<String, Object> pathParams = new HashMap<String, Object>();

        final MultiValueMap<String, String> queryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders headerParams = new HttpHeaders();
        final MultiValueMap<String, String> cookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> formParams = new LinkedMultiValueMap<String, Object>();

        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "quantity", quantity));
        
        final String[] localVarAccepts = { 
            "application/json"
        };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-key" };

        ParameterizedTypeReference<PagingServiceBundle> localVarReturnType = new ParameterizedTypeReference<PagingServiceBundle>() {};
        return apiClient.invokeAPI("/service/randomResources", HttpMethod.GET, pathParams, queryParams, postBody, headerParams, cookieParams, formParams, localVarAccept, localVarContentType, localVarAuthNames, localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param quantity Quantity to be fetched
     * @return PagingServiceBundle
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<PagingServiceBundle> getRandomResources1(@javax.annotation.Nullable String quantity) throws WebClientResponseException {
        ParameterizedTypeReference<PagingServiceBundle> localVarReturnType = new ParameterizedTypeReference<PagingServiceBundle>() {};
        return getRandomResources1RequestCreation(quantity).bodyToMono(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param quantity Quantity to be fetched
     * @return ResponseEntity&lt;PagingServiceBundle&gt;
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<ResponseEntity<PagingServiceBundle>> getRandomResources1WithHttpInfo(@javax.annotation.Nullable String quantity) throws WebClientResponseException {
        ParameterizedTypeReference<PagingServiceBundle> localVarReturnType = new ParameterizedTypeReference<PagingServiceBundle>() {};
        return getRandomResources1RequestCreation(quantity).toEntity(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param quantity Quantity to be fetched
     * @return ResponseSpec
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public ResponseSpec getRandomResources1WithResponseSpec(@javax.annotation.Nullable String quantity) throws WebClientResponseException {
        return getRandomResources1RequestCreation(quantity);
    }

    /**
     * Get the most current version of a specific Resource, providing the Resource id.
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @param catalogueId The catalogueId parameter
     * @return Service
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    private ResponseSpec getServiceRequestCreation(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix, @javax.annotation.Nullable String catalogueId) throws WebClientResponseException {
        Object postBody = null;
        // verify the required parameter 'prefix' is set
        if (prefix == null) {
            throw new WebClientResponseException("Missing the required parameter 'prefix' when calling getService", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // verify the required parameter 'suffix' is set
        if (suffix == null) {
            throw new WebClientResponseException("Missing the required parameter 'suffix' when calling getService", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // create path and map variables
        final Map<String, Object> pathParams = new HashMap<String, Object>();

        pathParams.put("prefix", prefix);
        pathParams.put("suffix", suffix);

        final MultiValueMap<String, String> queryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders headerParams = new HttpHeaders();
        final MultiValueMap<String, String> cookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> formParams = new LinkedMultiValueMap<String, Object>();

        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "catalogue_id", catalogueId));
        
        final String[] localVarAccepts = { 
            "application/json"
        };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-key" };

        ParameterizedTypeReference<Service> localVarReturnType = new ParameterizedTypeReference<Service>() {};
        return apiClient.invokeAPI("/service/{prefix}/{suffix}", HttpMethod.GET, pathParams, queryParams, postBody, headerParams, cookieParams, formParams, localVarAccept, localVarContentType, localVarAuthNames, localVarReturnType);
    }

    /**
     * Get the most current version of a specific Resource, providing the Resource id.
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @param catalogueId The catalogueId parameter
     * @return Service
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<Service> getService(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix, @javax.annotation.Nullable String catalogueId) throws WebClientResponseException {
        ParameterizedTypeReference<Service> localVarReturnType = new ParameterizedTypeReference<Service>() {};
        return getServiceRequestCreation(prefix, suffix, catalogueId).bodyToMono(localVarReturnType);
    }

    /**
     * Get the most current version of a specific Resource, providing the Resource id.
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @param catalogueId The catalogueId parameter
     * @return ResponseEntity&lt;Service&gt;
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<ResponseEntity<Service>> getServiceWithHttpInfo(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix, @javax.annotation.Nullable String catalogueId) throws WebClientResponseException {
        ParameterizedTypeReference<Service> localVarReturnType = new ParameterizedTypeReference<Service>() {};
        return getServiceRequestCreation(prefix, suffix, catalogueId).toEntity(localVarReturnType);
    }

    /**
     * Get the most current version of a specific Resource, providing the Resource id.
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @param catalogueId The catalogueId parameter
     * @return ResponseSpec
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public ResponseSpec getServiceWithResponseSpec(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix, @javax.annotation.Nullable String catalogueId) throws WebClientResponseException {
        return getServiceRequestCreation(prefix, suffix, catalogueId);
    }

    /**
     * Get all Resources in the catalogue organized by an attribute, e.g. get Resources organized in categories.
     * 
     * <p><b>200</b> - OK
     * @param field The field parameter
     * @return Map&lt;String, List&lt;Service&gt;&gt;
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    private ResponseSpec getServicesByRequestCreation(@javax.annotation.Nonnull String field) throws WebClientResponseException {
        Object postBody = null;
        // verify the required parameter 'field' is set
        if (field == null) {
            throw new WebClientResponseException("Missing the required parameter 'field' when calling getServicesBy", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // create path and map variables
        final Map<String, Object> pathParams = new HashMap<String, Object>();

        pathParams.put("field", field);

        final MultiValueMap<String, String> queryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders headerParams = new HttpHeaders();
        final MultiValueMap<String, String> cookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> formParams = new LinkedMultiValueMap<String, Object>();

        final String[] localVarAccepts = { 
            "application/json"
        };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-key" };

        ParameterizedTypeReference<Map<String, List<Service>>> localVarReturnType = new ParameterizedTypeReference<Map<String, List<Service>>>() {};
        return apiClient.invokeAPI("/service/by/{field}", HttpMethod.GET, pathParams, queryParams, postBody, headerParams, cookieParams, formParams, localVarAccept, localVarContentType, localVarAuthNames, localVarReturnType);
    }

    /**
     * Get all Resources in the catalogue organized by an attribute, e.g. get Resources organized in categories.
     * 
     * <p><b>200</b> - OK
     * @param field The field parameter
     * @return Map&lt;String, List&lt;Service&gt;&gt;
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<Map<String, List<Service>>> getServicesBy(@javax.annotation.Nonnull String field) throws WebClientResponseException {
        ParameterizedTypeReference<Map<String, List<Service>>> localVarReturnType = new ParameterizedTypeReference<Map<String, List<Service>>>() {};
        return getServicesByRequestCreation(field).bodyToMono(localVarReturnType);
    }

    /**
     * Get all Resources in the catalogue organized by an attribute, e.g. get Resources organized in categories.
     * 
     * <p><b>200</b> - OK
     * @param field The field parameter
     * @return ResponseEntity&lt;Map&lt;String, List&lt;Service&gt;&gt;&gt;
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<ResponseEntity<Map<String, List<Service>>>> getServicesByWithHttpInfo(@javax.annotation.Nonnull String field) throws WebClientResponseException {
        ParameterizedTypeReference<Map<String, List<Service>>> localVarReturnType = new ParameterizedTypeReference<Map<String, List<Service>>>() {};
        return getServicesByRequestCreation(field).toEntity(localVarReturnType);
    }

    /**
     * Get all Resources in the catalogue organized by an attribute, e.g. get Resources organized in categories.
     * 
     * <p><b>200</b> - OK
     * @param field The field parameter
     * @return ResponseSpec
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public ResponseSpec getServicesByWithResponseSpec(@javax.annotation.Nonnull String field) throws WebClientResponseException {
        return getServicesByRequestCreation(field);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param id The id parameter
     * @param keyword Keyword to refine the search
     * @param from Starting index in the result set
     * @param quantity Quantity to be fetched
     * @param sort Field to use for sorting
     * @param order Order of results
     * @return PagingServiceBundle
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    private ResponseSpec getServicesByCatalogueRequestCreation(@javax.annotation.Nonnull String id, @javax.annotation.Nullable String keyword, @javax.annotation.Nullable String from, @javax.annotation.Nullable String quantity, @javax.annotation.Nullable String sort, @javax.annotation.Nullable String order) throws WebClientResponseException {
        Object postBody = null;
        // verify the required parameter 'id' is set
        if (id == null) {
            throw new WebClientResponseException("Missing the required parameter 'id' when calling getServicesByCatalogue", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // create path and map variables
        final Map<String, Object> pathParams = new HashMap<String, Object>();

        pathParams.put("id", id);

        final MultiValueMap<String, String> queryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders headerParams = new HttpHeaders();
        final MultiValueMap<String, String> cookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> formParams = new LinkedMultiValueMap<String, Object>();

        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "keyword", keyword));
        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "from", from));
        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "quantity", quantity));
        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "sort", sort));
        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "order", order));
        
        final String[] localVarAccepts = { 
            "application/json"
        };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-key" };

        ParameterizedTypeReference<PagingServiceBundle> localVarReturnType = new ParameterizedTypeReference<PagingServiceBundle>() {};
        return apiClient.invokeAPI("/service/byCatalogue/{id}", HttpMethod.GET, pathParams, queryParams, postBody, headerParams, cookieParams, formParams, localVarAccept, localVarContentType, localVarAuthNames, localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param id The id parameter
     * @param keyword Keyword to refine the search
     * @param from Starting index in the result set
     * @param quantity Quantity to be fetched
     * @param sort Field to use for sorting
     * @param order Order of results
     * @return PagingServiceBundle
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<PagingServiceBundle> getServicesByCatalogue(@javax.annotation.Nonnull String id, @javax.annotation.Nullable String keyword, @javax.annotation.Nullable String from, @javax.annotation.Nullable String quantity, @javax.annotation.Nullable String sort, @javax.annotation.Nullable String order) throws WebClientResponseException {
        ParameterizedTypeReference<PagingServiceBundle> localVarReturnType = new ParameterizedTypeReference<PagingServiceBundle>() {};
        return getServicesByCatalogueRequestCreation(id, keyword, from, quantity, sort, order).bodyToMono(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param id The id parameter
     * @param keyword Keyword to refine the search
     * @param from Starting index in the result set
     * @param quantity Quantity to be fetched
     * @param sort Field to use for sorting
     * @param order Order of results
     * @return ResponseEntity&lt;PagingServiceBundle&gt;
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<ResponseEntity<PagingServiceBundle>> getServicesByCatalogueWithHttpInfo(@javax.annotation.Nonnull String id, @javax.annotation.Nullable String keyword, @javax.annotation.Nullable String from, @javax.annotation.Nullable String quantity, @javax.annotation.Nullable String sort, @javax.annotation.Nullable String order) throws WebClientResponseException {
        ParameterizedTypeReference<PagingServiceBundle> localVarReturnType = new ParameterizedTypeReference<PagingServiceBundle>() {};
        return getServicesByCatalogueRequestCreation(id, keyword, from, quantity, sort, order).toEntity(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param id The id parameter
     * @param keyword Keyword to refine the search
     * @param from Starting index in the result set
     * @param quantity Quantity to be fetched
     * @param sort Field to use for sorting
     * @param order Order of results
     * @return ResponseSpec
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public ResponseSpec getServicesByCatalogueWithResponseSpec(@javax.annotation.Nonnull String id, @javax.annotation.Nullable String keyword, @javax.annotation.Nullable String from, @javax.annotation.Nullable String quantity, @javax.annotation.Nullable String sort, @javax.annotation.Nullable String order) throws WebClientResponseException {
        return getServicesByCatalogueRequestCreation(id, keyword, from, quantity, sort, order);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @param catalogueId The catalogueId parameter
     * @param keyword Keyword to refine the search
     * @param from Starting index in the result set
     * @param quantity Quantity to be fetched
     * @param sort Field to use for sorting
     * @param order Order of results
     * @return PagingServiceBundle
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    private ResponseSpec getServicesByProviderRequestCreation(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix, @javax.annotation.Nullable String catalogueId, @javax.annotation.Nullable String keyword, @javax.annotation.Nullable String from, @javax.annotation.Nullable String quantity, @javax.annotation.Nullable String sort, @javax.annotation.Nullable String order) throws WebClientResponseException {
        Object postBody = null;
        // verify the required parameter 'prefix' is set
        if (prefix == null) {
            throw new WebClientResponseException("Missing the required parameter 'prefix' when calling getServicesByProvider", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // verify the required parameter 'suffix' is set
        if (suffix == null) {
            throw new WebClientResponseException("Missing the required parameter 'suffix' when calling getServicesByProvider", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // create path and map variables
        final Map<String, Object> pathParams = new HashMap<String, Object>();

        pathParams.put("prefix", prefix);
        pathParams.put("suffix", suffix);

        final MultiValueMap<String, String> queryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders headerParams = new HttpHeaders();
        final MultiValueMap<String, String> cookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> formParams = new LinkedMultiValueMap<String, Object>();

        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "catalogue_id", catalogueId));
        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "keyword", keyword));
        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "from", from));
        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "quantity", quantity));
        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "sort", sort));
        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "order", order));
        
        final String[] localVarAccepts = { 
            "application/json"
        };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-key" };

        ParameterizedTypeReference<PagingServiceBundle> localVarReturnType = new ParameterizedTypeReference<PagingServiceBundle>() {};
        return apiClient.invokeAPI("/service/byProvider/{prefix}/{suffix}", HttpMethod.GET, pathParams, queryParams, postBody, headerParams, cookieParams, formParams, localVarAccept, localVarContentType, localVarAuthNames, localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @param catalogueId The catalogueId parameter
     * @param keyword Keyword to refine the search
     * @param from Starting index in the result set
     * @param quantity Quantity to be fetched
     * @param sort Field to use for sorting
     * @param order Order of results
     * @return PagingServiceBundle
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<PagingServiceBundle> getServicesByProvider(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix, @javax.annotation.Nullable String catalogueId, @javax.annotation.Nullable String keyword, @javax.annotation.Nullable String from, @javax.annotation.Nullable String quantity, @javax.annotation.Nullable String sort, @javax.annotation.Nullable String order) throws WebClientResponseException {
        ParameterizedTypeReference<PagingServiceBundle> localVarReturnType = new ParameterizedTypeReference<PagingServiceBundle>() {};
        return getServicesByProviderRequestCreation(prefix, suffix, catalogueId, keyword, from, quantity, sort, order).bodyToMono(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @param catalogueId The catalogueId parameter
     * @param keyword Keyword to refine the search
     * @param from Starting index in the result set
     * @param quantity Quantity to be fetched
     * @param sort Field to use for sorting
     * @param order Order of results
     * @return ResponseEntity&lt;PagingServiceBundle&gt;
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<ResponseEntity<PagingServiceBundle>> getServicesByProviderWithHttpInfo(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix, @javax.annotation.Nullable String catalogueId, @javax.annotation.Nullable String keyword, @javax.annotation.Nullable String from, @javax.annotation.Nullable String quantity, @javax.annotation.Nullable String sort, @javax.annotation.Nullable String order) throws WebClientResponseException {
        ParameterizedTypeReference<PagingServiceBundle> localVarReturnType = new ParameterizedTypeReference<PagingServiceBundle>() {};
        return getServicesByProviderRequestCreation(prefix, suffix, catalogueId, keyword, from, quantity, sort, order).toEntity(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @param catalogueId The catalogueId parameter
     * @param keyword Keyword to refine the search
     * @param from Starting index in the result set
     * @param quantity Quantity to be fetched
     * @param sort Field to use for sorting
     * @param order Order of results
     * @return ResponseSpec
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public ResponseSpec getServicesByProviderWithResponseSpec(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix, @javax.annotation.Nullable String catalogueId, @javax.annotation.Nullable String keyword, @javax.annotation.Nullable String from, @javax.annotation.Nullable String quantity, @javax.annotation.Nullable String sort, @javax.annotation.Nullable String order) throws WebClientResponseException {
        return getServicesByProviderRequestCreation(prefix, suffix, catalogueId, keyword, from, quantity, sort, order);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @param catalogueId The catalogueId parameter
     * @param keyword Keyword to refine the search
     * @param from Starting index in the result set
     * @param quantity Quantity to be fetched
     * @param sort Field to use for sorting
     * @param order Order of results
     * @return PagingObject
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    private ResponseSpec getSharedResources1RequestCreation(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix, @javax.annotation.Nullable String catalogueId, @javax.annotation.Nullable String keyword, @javax.annotation.Nullable String from, @javax.annotation.Nullable String quantity, @javax.annotation.Nullable String sort, @javax.annotation.Nullable String order) throws WebClientResponseException {
        Object postBody = null;
        // verify the required parameter 'prefix' is set
        if (prefix == null) {
            throw new WebClientResponseException("Missing the required parameter 'prefix' when calling getSharedResources1", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // verify the required parameter 'suffix' is set
        if (suffix == null) {
            throw new WebClientResponseException("Missing the required parameter 'suffix' when calling getSharedResources1", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // create path and map variables
        final Map<String, Object> pathParams = new HashMap<String, Object>();

        pathParams.put("prefix", prefix);
        pathParams.put("suffix", suffix);

        final MultiValueMap<String, String> queryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders headerParams = new HttpHeaders();
        final MultiValueMap<String, String> cookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> formParams = new LinkedMultiValueMap<String, Object>();

        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "catalogue_id", catalogueId));
        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "keyword", keyword));
        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "from", from));
        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "quantity", quantity));
        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "sort", sort));
        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "order", order));
        
        final String[] localVarAccepts = { 
            "application/json"
        };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-key" };

        ParameterizedTypeReference<PagingObject> localVarReturnType = new ParameterizedTypeReference<PagingObject>() {};
        return apiClient.invokeAPI("/service/getSharedResources/{prefix}/{suffix}", HttpMethod.GET, pathParams, queryParams, postBody, headerParams, cookieParams, formParams, localVarAccept, localVarContentType, localVarAuthNames, localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @param catalogueId The catalogueId parameter
     * @param keyword Keyword to refine the search
     * @param from Starting index in the result set
     * @param quantity Quantity to be fetched
     * @param sort Field to use for sorting
     * @param order Order of results
     * @return PagingObject
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<PagingObject> getSharedResources1(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix, @javax.annotation.Nullable String catalogueId, @javax.annotation.Nullable String keyword, @javax.annotation.Nullable String from, @javax.annotation.Nullable String quantity, @javax.annotation.Nullable String sort, @javax.annotation.Nullable String order) throws WebClientResponseException {
        ParameterizedTypeReference<PagingObject> localVarReturnType = new ParameterizedTypeReference<PagingObject>() {};
        return getSharedResources1RequestCreation(prefix, suffix, catalogueId, keyword, from, quantity, sort, order).bodyToMono(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @param catalogueId The catalogueId parameter
     * @param keyword Keyword to refine the search
     * @param from Starting index in the result set
     * @param quantity Quantity to be fetched
     * @param sort Field to use for sorting
     * @param order Order of results
     * @return ResponseEntity&lt;PagingObject&gt;
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<ResponseEntity<PagingObject>> getSharedResources1WithHttpInfo(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix, @javax.annotation.Nullable String catalogueId, @javax.annotation.Nullable String keyword, @javax.annotation.Nullable String from, @javax.annotation.Nullable String quantity, @javax.annotation.Nullable String sort, @javax.annotation.Nullable String order) throws WebClientResponseException {
        ParameterizedTypeReference<PagingObject> localVarReturnType = new ParameterizedTypeReference<PagingObject>() {};
        return getSharedResources1RequestCreation(prefix, suffix, catalogueId, keyword, from, quantity, sort, order).toEntity(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @param catalogueId The catalogueId parameter
     * @param keyword Keyword to refine the search
     * @param from Starting index in the result set
     * @param quantity Quantity to be fetched
     * @param sort Field to use for sorting
     * @param order Order of results
     * @return ResponseSpec
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public ResponseSpec getSharedResources1WithResponseSpec(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix, @javax.annotation.Nullable String catalogueId, @javax.annotation.Nullable String keyword, @javax.annotation.Nullable String from, @javax.annotation.Nullable String quantity, @javax.annotation.Nullable String sort, @javax.annotation.Nullable String order) throws WebClientResponseException {
        return getSharedResources1RequestCreation(prefix, suffix, catalogueId, keyword, from, quantity, sort, order);
    }

    /**
     * Get a list of Resources based on a set of ids.
     * 
     * <p><b>200</b> - OK
     * @param ids The ids parameter
     * @return List&lt;Service&gt;
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    private ResponseSpec getSomeServicesRequestCreation(@javax.annotation.Nonnull List<String> ids) throws WebClientResponseException {
        Object postBody = null;
        // verify the required parameter 'ids' is set
        if (ids == null) {
            throw new WebClientResponseException("Missing the required parameter 'ids' when calling getSomeServices", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // create path and map variables
        final Map<String, Object> pathParams = new HashMap<String, Object>();

        final MultiValueMap<String, String> queryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders headerParams = new HttpHeaders();
        final MultiValueMap<String, String> cookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> formParams = new LinkedMultiValueMap<String, Object>();

        queryParams.putAll(apiClient.parameterToMultiValueMap(ApiClient.CollectionFormat.valueOf("multi".toUpperCase(Locale.ROOT)), "ids", ids));
        
        final String[] localVarAccepts = { 
            "application/json"
        };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-key" };

        ParameterizedTypeReference<Service> localVarReturnType = new ParameterizedTypeReference<Service>() {};
        return apiClient.invokeAPI("/service/ids", HttpMethod.GET, pathParams, queryParams, postBody, headerParams, cookieParams, formParams, localVarAccept, localVarContentType, localVarAuthNames, localVarReturnType);
    }

    /**
     * Get a list of Resources based on a set of ids.
     * 
     * <p><b>200</b> - OK
     * @param ids The ids parameter
     * @return List&lt;Service&gt;
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Flux<Service> getSomeServices(@javax.annotation.Nonnull List<String> ids) throws WebClientResponseException {
        ParameterizedTypeReference<Service> localVarReturnType = new ParameterizedTypeReference<Service>() {};
        return getSomeServicesRequestCreation(ids).bodyToFlux(localVarReturnType);
    }

    /**
     * Get a list of Resources based on a set of ids.
     * 
     * <p><b>200</b> - OK
     * @param ids The ids parameter
     * @return ResponseEntity&lt;List&lt;Service&gt;&gt;
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<ResponseEntity<List<Service>>> getSomeServicesWithHttpInfo(@javax.annotation.Nonnull List<String> ids) throws WebClientResponseException {
        ParameterizedTypeReference<Service> localVarReturnType = new ParameterizedTypeReference<Service>() {};
        return getSomeServicesRequestCreation(ids).toEntityList(localVarReturnType);
    }

    /**
     * Get a list of Resources based on a set of ids.
     * 
     * <p><b>200</b> - OK
     * @param ids The ids parameter
     * @return ResponseSpec
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public ResponseSpec getSomeServicesWithResponseSpec(@javax.annotation.Nonnull List<String> ids) throws WebClientResponseException {
        return getSomeServicesRequestCreation(ids);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @param catalogueId The catalogueId parameter
     * @return PagingLoggingInfo
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    private ResponseSpec loggingInfoHistory1RequestCreation(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix, @javax.annotation.Nullable String catalogueId) throws WebClientResponseException {
        Object postBody = null;
        // verify the required parameter 'prefix' is set
        if (prefix == null) {
            throw new WebClientResponseException("Missing the required parameter 'prefix' when calling loggingInfoHistory1", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // verify the required parameter 'suffix' is set
        if (suffix == null) {
            throw new WebClientResponseException("Missing the required parameter 'suffix' when calling loggingInfoHistory1", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // create path and map variables
        final Map<String, Object> pathParams = new HashMap<String, Object>();

        pathParams.put("prefix", prefix);
        pathParams.put("suffix", suffix);

        final MultiValueMap<String, String> queryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders headerParams = new HttpHeaders();
        final MultiValueMap<String, String> cookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> formParams = new LinkedMultiValueMap<String, Object>();

        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "catalogue_id", catalogueId));
        
        final String[] localVarAccepts = { 
            "application/json"
        };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-key" };

        ParameterizedTypeReference<PagingLoggingInfo> localVarReturnType = new ParameterizedTypeReference<PagingLoggingInfo>() {};
        return apiClient.invokeAPI("/service/loggingInfoHistory/{prefix}/{suffix}", HttpMethod.GET, pathParams, queryParams, postBody, headerParams, cookieParams, formParams, localVarAccept, localVarContentType, localVarAuthNames, localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @param catalogueId The catalogueId parameter
     * @return PagingLoggingInfo
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<PagingLoggingInfo> loggingInfoHistory1(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix, @javax.annotation.Nullable String catalogueId) throws WebClientResponseException {
        ParameterizedTypeReference<PagingLoggingInfo> localVarReturnType = new ParameterizedTypeReference<PagingLoggingInfo>() {};
        return loggingInfoHistory1RequestCreation(prefix, suffix, catalogueId).bodyToMono(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @param catalogueId The catalogueId parameter
     * @return ResponseEntity&lt;PagingLoggingInfo&gt;
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<ResponseEntity<PagingLoggingInfo>> loggingInfoHistory1WithHttpInfo(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix, @javax.annotation.Nullable String catalogueId) throws WebClientResponseException {
        ParameterizedTypeReference<PagingLoggingInfo> localVarReturnType = new ParameterizedTypeReference<PagingLoggingInfo>() {};
        return loggingInfoHistory1RequestCreation(prefix, suffix, catalogueId).toEntity(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @param catalogueId The catalogueId parameter
     * @return ResponseSpec
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public ResponseSpec loggingInfoHistory1WithResponseSpec(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix, @javax.annotation.Nullable String catalogueId) throws WebClientResponseException {
        return loggingInfoHistory1RequestCreation(prefix, suffix, catalogueId);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @return BrowsingService
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    private ResponseSpec pendingTemplates1RequestCreation() throws WebClientResponseException {
        Object postBody = null;
        // create path and map variables
        final Map<String, Object> pathParams = new HashMap<String, Object>();

        final MultiValueMap<String, String> queryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders headerParams = new HttpHeaders();
        final MultiValueMap<String, String> cookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> formParams = new LinkedMultiValueMap<String, Object>();

        final String[] localVarAccepts = { 
            "application/json"
        };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-key" };

        ParameterizedTypeReference<BrowsingService> localVarReturnType = new ParameterizedTypeReference<BrowsingService>() {};
        return apiClient.invokeAPI("/service/pending/all", HttpMethod.GET, pathParams, queryParams, postBody, headerParams, cookieParams, formParams, localVarAccept, localVarContentType, localVarAuthNames, localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @return BrowsingService
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<BrowsingService> pendingTemplates1() throws WebClientResponseException {
        ParameterizedTypeReference<BrowsingService> localVarReturnType = new ParameterizedTypeReference<BrowsingService>() {};
        return pendingTemplates1RequestCreation().bodyToMono(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @return ResponseEntity&lt;BrowsingService&gt;
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<ResponseEntity<BrowsingService>> pendingTemplates1WithHttpInfo() throws WebClientResponseException {
        ParameterizedTypeReference<BrowsingService> localVarReturnType = new ParameterizedTypeReference<BrowsingService>() {};
        return pendingTemplates1RequestCreation().toEntity(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @return ResponseSpec
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public ResponseSpec pendingTemplates1WithResponseSpec() throws WebClientResponseException {
        return pendingTemplates1RequestCreation();
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    private ResponseSpec sendEmailNotificationsToProvidersWithOutdatedResources1RequestCreation(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix) throws WebClientResponseException {
        Object postBody = null;
        // verify the required parameter 'prefix' is set
        if (prefix == null) {
            throw new WebClientResponseException("Missing the required parameter 'prefix' when calling sendEmailNotificationsToProvidersWithOutdatedResources1", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // verify the required parameter 'suffix' is set
        if (suffix == null) {
            throw new WebClientResponseException("Missing the required parameter 'suffix' when calling sendEmailNotificationsToProvidersWithOutdatedResources1", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // create path and map variables
        final Map<String, Object> pathParams = new HashMap<String, Object>();

        pathParams.put("prefix", prefix);
        pathParams.put("suffix", suffix);

        final MultiValueMap<String, String> queryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders headerParams = new HttpHeaders();
        final MultiValueMap<String, String> cookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> formParams = new LinkedMultiValueMap<String, Object>();

        final String[] localVarAccepts = { };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-key" };

        ParameterizedTypeReference<Void> localVarReturnType = new ParameterizedTypeReference<Void>() {};
        return apiClient.invokeAPI("/service/sendEmailForOutdatedResource/{prefix}/{suffix}", HttpMethod.GET, pathParams, queryParams, postBody, headerParams, cookieParams, formParams, localVarAccept, localVarContentType, localVarAuthNames, localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<Void> sendEmailNotificationsToProvidersWithOutdatedResources1(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix) throws WebClientResponseException {
        ParameterizedTypeReference<Void> localVarReturnType = new ParameterizedTypeReference<Void>() {};
        return sendEmailNotificationsToProvidersWithOutdatedResources1RequestCreation(prefix, suffix).bodyToMono(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<ResponseEntity<Void>> sendEmailNotificationsToProvidersWithOutdatedResources1WithHttpInfo(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix) throws WebClientResponseException {
        ParameterizedTypeReference<Void> localVarReturnType = new ParameterizedTypeReference<Void>() {};
        return sendEmailNotificationsToProvidersWithOutdatedResources1RequestCreation(prefix, suffix).toEntity(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @return ResponseSpec
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public ResponseSpec sendEmailNotificationsToProvidersWithOutdatedResources1WithResponseSpec(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix) throws WebClientResponseException {
        return sendEmailNotificationsToProvidersWithOutdatedResources1RequestCreation(prefix, suffix);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @param active The active parameter
     * @return ServiceBundle
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    private ResponseSpec setActive1RequestCreation(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix, @javax.annotation.Nonnull Boolean active) throws WebClientResponseException {
        Object postBody = null;
        // verify the required parameter 'prefix' is set
        if (prefix == null) {
            throw new WebClientResponseException("Missing the required parameter 'prefix' when calling setActive1", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // verify the required parameter 'suffix' is set
        if (suffix == null) {
            throw new WebClientResponseException("Missing the required parameter 'suffix' when calling setActive1", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // verify the required parameter 'active' is set
        if (active == null) {
            throw new WebClientResponseException("Missing the required parameter 'active' when calling setActive1", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // create path and map variables
        final Map<String, Object> pathParams = new HashMap<String, Object>();

        pathParams.put("prefix", prefix);
        pathParams.put("suffix", suffix);

        final MultiValueMap<String, String> queryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders headerParams = new HttpHeaders();
        final MultiValueMap<String, String> cookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> formParams = new LinkedMultiValueMap<String, Object>();

        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "active", active));
        
        final String[] localVarAccepts = { 
            "application/json"
        };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-key" };

        ParameterizedTypeReference<ServiceBundle> localVarReturnType = new ParameterizedTypeReference<ServiceBundle>() {};
        return apiClient.invokeAPI("/service/publish/{prefix}/{suffix}", HttpMethod.PATCH, pathParams, queryParams, postBody, headerParams, cookieParams, formParams, localVarAccept, localVarContentType, localVarAuthNames, localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @param active The active parameter
     * @return ServiceBundle
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<ServiceBundle> setActive1(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix, @javax.annotation.Nonnull Boolean active) throws WebClientResponseException {
        ParameterizedTypeReference<ServiceBundle> localVarReturnType = new ParameterizedTypeReference<ServiceBundle>() {};
        return setActive1RequestCreation(prefix, suffix, active).bodyToMono(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @param active The active parameter
     * @return ResponseEntity&lt;ServiceBundle&gt;
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<ResponseEntity<ServiceBundle>> setActive1WithHttpInfo(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix, @javax.annotation.Nonnull Boolean active) throws WebClientResponseException {
        ParameterizedTypeReference<ServiceBundle> localVarReturnType = new ParameterizedTypeReference<ServiceBundle>() {};
        return setActive1RequestCreation(prefix, suffix, active).toEntity(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @param active The active parameter
     * @return ResponseSpec
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public ResponseSpec setActive1WithResponseSpec(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix, @javax.annotation.Nonnull Boolean active) throws WebClientResponseException {
        return setActive1RequestCreation(prefix, suffix, active);
    }

    /**
     * Suspends a specific Service.
     * 
     * <p><b>200</b> - OK
     * @param serviceId The serviceId parameter
     * @param catalogueId The catalogueId parameter
     * @param suspend The suspend parameter
     * @return ServiceBundle
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    private ResponseSpec suspendServiceRequestCreation(@javax.annotation.Nonnull String serviceId, @javax.annotation.Nonnull String catalogueId, @javax.annotation.Nonnull Boolean suspend) throws WebClientResponseException {
        Object postBody = null;
        // verify the required parameter 'serviceId' is set
        if (serviceId == null) {
            throw new WebClientResponseException("Missing the required parameter 'serviceId' when calling suspendService", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // verify the required parameter 'catalogueId' is set
        if (catalogueId == null) {
            throw new WebClientResponseException("Missing the required parameter 'catalogueId' when calling suspendService", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // verify the required parameter 'suspend' is set
        if (suspend == null) {
            throw new WebClientResponseException("Missing the required parameter 'suspend' when calling suspendService", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // create path and map variables
        final Map<String, Object> pathParams = new HashMap<String, Object>();

        final MultiValueMap<String, String> queryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders headerParams = new HttpHeaders();
        final MultiValueMap<String, String> cookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> formParams = new LinkedMultiValueMap<String, Object>();

        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "serviceId", serviceId));
        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "catalogueId", catalogueId));
        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "suspend", suspend));
        
        final String[] localVarAccepts = { 
            "application/json"
        };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-key" };

        ParameterizedTypeReference<ServiceBundle> localVarReturnType = new ParameterizedTypeReference<ServiceBundle>() {};
        return apiClient.invokeAPI("/service/suspend", HttpMethod.PUT, pathParams, queryParams, postBody, headerParams, cookieParams, formParams, localVarAccept, localVarContentType, localVarAuthNames, localVarReturnType);
    }

    /**
     * Suspends a specific Service.
     * 
     * <p><b>200</b> - OK
     * @param serviceId The serviceId parameter
     * @param catalogueId The catalogueId parameter
     * @param suspend The suspend parameter
     * @return ServiceBundle
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<ServiceBundle> suspendService(@javax.annotation.Nonnull String serviceId, @javax.annotation.Nonnull String catalogueId, @javax.annotation.Nonnull Boolean suspend) throws WebClientResponseException {
        ParameterizedTypeReference<ServiceBundle> localVarReturnType = new ParameterizedTypeReference<ServiceBundle>() {};
        return suspendServiceRequestCreation(serviceId, catalogueId, suspend).bodyToMono(localVarReturnType);
    }

    /**
     * Suspends a specific Service.
     * 
     * <p><b>200</b> - OK
     * @param serviceId The serviceId parameter
     * @param catalogueId The catalogueId parameter
     * @param suspend The suspend parameter
     * @return ResponseEntity&lt;ServiceBundle&gt;
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<ResponseEntity<ServiceBundle>> suspendServiceWithHttpInfo(@javax.annotation.Nonnull String serviceId, @javax.annotation.Nonnull String catalogueId, @javax.annotation.Nonnull Boolean suspend) throws WebClientResponseException {
        ParameterizedTypeReference<ServiceBundle> localVarReturnType = new ParameterizedTypeReference<ServiceBundle>() {};
        return suspendServiceRequestCreation(serviceId, catalogueId, suspend).toEntity(localVarReturnType);
    }

    /**
     * Suspends a specific Service.
     * 
     * <p><b>200</b> - OK
     * @param serviceId The serviceId parameter
     * @param catalogueId The catalogueId parameter
     * @param suspend The suspend parameter
     * @return ResponseSpec
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public ResponseSpec suspendServiceWithResponseSpec(@javax.annotation.Nonnull String serviceId, @javax.annotation.Nonnull String catalogueId, @javax.annotation.Nonnull Boolean suspend) throws WebClientResponseException {
        return suspendServiceRequestCreation(serviceId, catalogueId, suspend);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param service The service parameter
     * @return Service
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    private ResponseSpec transformServiceRequestCreation(@javax.annotation.Nonnull Service service) throws WebClientResponseException {
        Object postBody = service;
        // verify the required parameter 'service' is set
        if (service == null) {
            throw new WebClientResponseException("Missing the required parameter 'service' when calling transformService", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // create path and map variables
        final Map<String, Object> pathParams = new HashMap<String, Object>();

        final MultiValueMap<String, String> queryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders headerParams = new HttpHeaders();
        final MultiValueMap<String, String> cookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> formParams = new LinkedMultiValueMap<String, Object>();

        final String[] localVarAccepts = { 
            "application/json"
        };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { 
            "application/json"
        };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-key" };

        ParameterizedTypeReference<Service> localVarReturnType = new ParameterizedTypeReference<Service>() {};
        return apiClient.invokeAPI("/service/draft/transform", HttpMethod.PUT, pathParams, queryParams, postBody, headerParams, cookieParams, formParams, localVarAccept, localVarContentType, localVarAuthNames, localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param service The service parameter
     * @return Service
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<Service> transformService(@javax.annotation.Nonnull Service service) throws WebClientResponseException {
        ParameterizedTypeReference<Service> localVarReturnType = new ParameterizedTypeReference<Service>() {};
        return transformServiceRequestCreation(service).bodyToMono(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param service The service parameter
     * @return ResponseEntity&lt;Service&gt;
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<ResponseEntity<Service>> transformServiceWithHttpInfo(@javax.annotation.Nonnull Service service) throws WebClientResponseException {
        ParameterizedTypeReference<Service> localVarReturnType = new ParameterizedTypeReference<Service>() {};
        return transformServiceRequestCreation(service).toEntity(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param service The service parameter
     * @return ResponseSpec
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public ResponseSpec transformServiceWithResponseSpec(@javax.annotation.Nonnull Service service) throws WebClientResponseException {
        return transformServiceRequestCreation(service);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param serviceBundle The serviceBundle parameter
     * @return ServiceBundle
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    private ResponseSpec updateBundleRequestCreation(@javax.annotation.Nonnull ServiceBundle serviceBundle) throws WebClientResponseException {
        Object postBody = serviceBundle;
        // verify the required parameter 'serviceBundle' is set
        if (serviceBundle == null) {
            throw new WebClientResponseException("Missing the required parameter 'serviceBundle' when calling updateBundle", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // create path and map variables
        final Map<String, Object> pathParams = new HashMap<String, Object>();

        final MultiValueMap<String, String> queryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders headerParams = new HttpHeaders();
        final MultiValueMap<String, String> cookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> formParams = new LinkedMultiValueMap<String, Object>();

        final String[] localVarAccepts = { 
            "application/json"
        };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { 
            "application/json"
        };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-key" };

        ParameterizedTypeReference<ServiceBundle> localVarReturnType = new ParameterizedTypeReference<ServiceBundle>() {};
        return apiClient.invokeAPI("/service/bundle", HttpMethod.PUT, pathParams, queryParams, postBody, headerParams, cookieParams, formParams, localVarAccept, localVarContentType, localVarAuthNames, localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param serviceBundle The serviceBundle parameter
     * @return ServiceBundle
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<ServiceBundle> updateBundle(@javax.annotation.Nonnull ServiceBundle serviceBundle) throws WebClientResponseException {
        ParameterizedTypeReference<ServiceBundle> localVarReturnType = new ParameterizedTypeReference<ServiceBundle>() {};
        return updateBundleRequestCreation(serviceBundle).bodyToMono(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param serviceBundle The serviceBundle parameter
     * @return ResponseEntity&lt;ServiceBundle&gt;
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<ResponseEntity<ServiceBundle>> updateBundleWithHttpInfo(@javax.annotation.Nonnull ServiceBundle serviceBundle) throws WebClientResponseException {
        ParameterizedTypeReference<ServiceBundle> localVarReturnType = new ParameterizedTypeReference<ServiceBundle>() {};
        return updateBundleRequestCreation(serviceBundle).toEntity(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param serviceBundle The serviceBundle parameter
     * @return ResponseSpec
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public ResponseSpec updateBundleWithResponseSpec(@javax.annotation.Nonnull ServiceBundle serviceBundle) throws WebClientResponseException {
        return updateBundleRequestCreation(serviceBundle);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param service The service parameter
     * @return Service
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    private ResponseSpec updateDraftServiceRequestCreation(@javax.annotation.Nonnull Service service) throws WebClientResponseException {
        Object postBody = service;
        // verify the required parameter 'service' is set
        if (service == null) {
            throw new WebClientResponseException("Missing the required parameter 'service' when calling updateDraftService", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // create path and map variables
        final Map<String, Object> pathParams = new HashMap<String, Object>();

        final MultiValueMap<String, String> queryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders headerParams = new HttpHeaders();
        final MultiValueMap<String, String> cookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> formParams = new LinkedMultiValueMap<String, Object>();

        final String[] localVarAccepts = { 
            "application/json"
        };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { 
            "application/json"
        };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-key" };

        ParameterizedTypeReference<Service> localVarReturnType = new ParameterizedTypeReference<Service>() {};
        return apiClient.invokeAPI("/service/draft", HttpMethod.PUT, pathParams, queryParams, postBody, headerParams, cookieParams, formParams, localVarAccept, localVarContentType, localVarAuthNames, localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param service The service parameter
     * @return Service
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<Service> updateDraftService(@javax.annotation.Nonnull Service service) throws WebClientResponseException {
        ParameterizedTypeReference<Service> localVarReturnType = new ParameterizedTypeReference<Service>() {};
        return updateDraftServiceRequestCreation(service).bodyToMono(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param service The service parameter
     * @return ResponseEntity&lt;Service&gt;
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<ResponseEntity<Service>> updateDraftServiceWithHttpInfo(@javax.annotation.Nonnull Service service) throws WebClientResponseException {
        ParameterizedTypeReference<Service> localVarReturnType = new ParameterizedTypeReference<Service>() {};
        return updateDraftServiceRequestCreation(service).toEntity(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param service The service parameter
     * @return ResponseSpec
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public ResponseSpec updateDraftServiceWithResponseSpec(@javax.annotation.Nonnull Service service) throws WebClientResponseException {
        return updateDraftServiceRequestCreation(service);
    }

    /**
     * Updates the Resource assigned the given id with the given Resource, keeping a version of revisions.
     * 
     * <p><b>200</b> - OK
     * @param service The service parameter
     * @param comment The comment parameter
     * @return Service
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    private ResponseSpec updateServiceRequestCreation(@javax.annotation.Nonnull Service service, @javax.annotation.Nullable String comment) throws WebClientResponseException {
        Object postBody = service;
        // verify the required parameter 'service' is set
        if (service == null) {
            throw new WebClientResponseException("Missing the required parameter 'service' when calling updateService", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // create path and map variables
        final Map<String, Object> pathParams = new HashMap<String, Object>();

        final MultiValueMap<String, String> queryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders headerParams = new HttpHeaders();
        final MultiValueMap<String, String> cookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> formParams = new LinkedMultiValueMap<String, Object>();

        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "comment", comment));
        
        final String[] localVarAccepts = { 
            "application/json"
        };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { 
            "application/json"
        };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-key" };

        ParameterizedTypeReference<Service> localVarReturnType = new ParameterizedTypeReference<Service>() {};
        return apiClient.invokeAPI("/service", HttpMethod.PUT, pathParams, queryParams, postBody, headerParams, cookieParams, formParams, localVarAccept, localVarContentType, localVarAuthNames, localVarReturnType);
    }

    /**
     * Updates the Resource assigned the given id with the given Resource, keeping a version of revisions.
     * 
     * <p><b>200</b> - OK
     * @param service The service parameter
     * @param comment The comment parameter
     * @return Service
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<Service> updateService(@javax.annotation.Nonnull Service service, @javax.annotation.Nullable String comment) throws WebClientResponseException {
        ParameterizedTypeReference<Service> localVarReturnType = new ParameterizedTypeReference<Service>() {};
        return updateServiceRequestCreation(service, comment).bodyToMono(localVarReturnType);
    }

    /**
     * Updates the Resource assigned the given id with the given Resource, keeping a version of revisions.
     * 
     * <p><b>200</b> - OK
     * @param service The service parameter
     * @param comment The comment parameter
     * @return ResponseEntity&lt;Service&gt;
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<ResponseEntity<Service>> updateServiceWithHttpInfo(@javax.annotation.Nonnull Service service, @javax.annotation.Nullable String comment) throws WebClientResponseException {
        ParameterizedTypeReference<Service> localVarReturnType = new ParameterizedTypeReference<Service>() {};
        return updateServiceRequestCreation(service, comment).toEntity(localVarReturnType);
    }

    /**
     * Updates the Resource assigned the given id with the given Resource, keeping a version of revisions.
     * 
     * <p><b>200</b> - OK
     * @param service The service parameter
     * @param comment The comment parameter
     * @return ResponseSpec
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public ResponseSpec updateServiceWithResponseSpec(@javax.annotation.Nonnull Service service, @javax.annotation.Nullable String comment) throws WebClientResponseException {
        return updateServiceRequestCreation(service, comment);
    }

    /**
     * Validates the Service without actually changing the repository.
     * 
     * <p><b>200</b> - OK
     * @param service The service parameter
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    private ResponseSpec validate2RequestCreation(@javax.annotation.Nonnull Service service) throws WebClientResponseException {
        Object postBody = service;
        // verify the required parameter 'service' is set
        if (service == null) {
            throw new WebClientResponseException("Missing the required parameter 'service' when calling validate2", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // create path and map variables
        final Map<String, Object> pathParams = new HashMap<String, Object>();

        final MultiValueMap<String, String> queryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders headerParams = new HttpHeaders();
        final MultiValueMap<String, String> cookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> formParams = new LinkedMultiValueMap<String, Object>();

        final String[] localVarAccepts = { };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { 
            "application/json"
        };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-key" };

        ParameterizedTypeReference<Void> localVarReturnType = new ParameterizedTypeReference<Void>() {};
        return apiClient.invokeAPI("/service/validate", HttpMethod.POST, pathParams, queryParams, postBody, headerParams, cookieParams, formParams, localVarAccept, localVarContentType, localVarAuthNames, localVarReturnType);
    }

    /**
     * Validates the Service without actually changing the repository.
     * 
     * <p><b>200</b> - OK
     * @param service The service parameter
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<Void> validate2(@javax.annotation.Nonnull Service service) throws WebClientResponseException {
        ParameterizedTypeReference<Void> localVarReturnType = new ParameterizedTypeReference<Void>() {};
        return validate2RequestCreation(service).bodyToMono(localVarReturnType);
    }

    /**
     * Validates the Service without actually changing the repository.
     * 
     * <p><b>200</b> - OK
     * @param service The service parameter
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<ResponseEntity<Void>> validate2WithHttpInfo(@javax.annotation.Nonnull Service service) throws WebClientResponseException {
        ParameterizedTypeReference<Void> localVarReturnType = new ParameterizedTypeReference<Void>() {};
        return validate2RequestCreation(service).toEntity(localVarReturnType);
    }

    /**
     * Validates the Service without actually changing the repository.
     * 
     * <p><b>200</b> - OK
     * @param service The service parameter
     * @return ResponseSpec
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public ResponseSpec validate2WithResponseSpec(@javax.annotation.Nonnull Service service) throws WebClientResponseException {
        return validate2RequestCreation(service);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @param active The active parameter
     * @param status The status parameter
     * @return ServiceBundle
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    private ResponseSpec verifyResourceRequestCreation(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix, @javax.annotation.Nullable Boolean active, @javax.annotation.Nullable String status) throws WebClientResponseException {
        Object postBody = null;
        // verify the required parameter 'prefix' is set
        if (prefix == null) {
            throw new WebClientResponseException("Missing the required parameter 'prefix' when calling verifyResource", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // verify the required parameter 'suffix' is set
        if (suffix == null) {
            throw new WebClientResponseException("Missing the required parameter 'suffix' when calling verifyResource", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // create path and map variables
        final Map<String, Object> pathParams = new HashMap<String, Object>();

        pathParams.put("prefix", prefix);
        pathParams.put("suffix", suffix);

        final MultiValueMap<String, String> queryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders headerParams = new HttpHeaders();
        final MultiValueMap<String, String> cookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> formParams = new LinkedMultiValueMap<String, Object>();

        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "active", active));
        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "status", status));
        
        final String[] localVarAccepts = { 
            "application/json"
        };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-key" };

        ParameterizedTypeReference<ServiceBundle> localVarReturnType = new ParameterizedTypeReference<ServiceBundle>() {};
        return apiClient.invokeAPI("/service/verifyResource/{prefix}/{suffix}", HttpMethod.PATCH, pathParams, queryParams, postBody, headerParams, cookieParams, formParams, localVarAccept, localVarContentType, localVarAuthNames, localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @param active The active parameter
     * @param status The status parameter
     * @return ServiceBundle
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<ServiceBundle> verifyResource(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix, @javax.annotation.Nullable Boolean active, @javax.annotation.Nullable String status) throws WebClientResponseException {
        ParameterizedTypeReference<ServiceBundle> localVarReturnType = new ParameterizedTypeReference<ServiceBundle>() {};
        return verifyResourceRequestCreation(prefix, suffix, active, status).bodyToMono(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @param active The active parameter
     * @param status The status parameter
     * @return ResponseEntity&lt;ServiceBundle&gt;
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<ResponseEntity<ServiceBundle>> verifyResourceWithHttpInfo(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix, @javax.annotation.Nullable Boolean active, @javax.annotation.Nullable String status) throws WebClientResponseException {
        ParameterizedTypeReference<ServiceBundle> localVarReturnType = new ParameterizedTypeReference<ServiceBundle>() {};
        return verifyResourceRequestCreation(prefix, suffix, active, status).toEntity(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @param active The active parameter
     * @param status The status parameter
     * @return ResponseSpec
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public ResponseSpec verifyResourceWithResponseSpec(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix, @javax.annotation.Nullable Boolean active, @javax.annotation.Nullable String status) throws WebClientResponseException {
        return verifyResourceRequestCreation(prefix, suffix, active, status);
    }
}
