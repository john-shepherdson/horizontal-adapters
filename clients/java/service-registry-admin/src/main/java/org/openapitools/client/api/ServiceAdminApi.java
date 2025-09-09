package org.openapitools.client.api;

import org.openapitools.client.ApiClient;

import org.openapitools.client.model.BrowsingService;
import org.openapitools.client.model.PagingServiceBundle;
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

@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", date = "2025-09-09T18:15:49.189221324+03:00[Europe/Athens]", comments = "Generator version: 7.14.0")
public class ServiceAdminApi {
    private ApiClient apiClient;

    public ServiceAdminApi() {
        this(new ApiClient());
    }

    public ServiceAdminApi(ApiClient apiClient) {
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
