package org.openapitools.client.api;

import org.openapitools.client.ApiClient;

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

@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", date = "2025-08-26T13:50:22.448872604+03:00[Europe/Athens]", comments = "Generator version: 7.14.0")
public class ServiceReadApi {
    private ApiClient apiClient;

    public ServiceReadApi() {
        this(new ApiClient());
    }

    public ServiceReadApi(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    public ApiClient getApiClient() {
        return apiClient;
    }

    public void setApiClient(ApiClient apiClient) {
        this.apiClient = apiClient;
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
     * @param keyword Keyword to refine the search
     * @param from Starting index in the result set
     * @param quantity Quantity to be fetched
     * @param sort Field to use for sorting
     * @param order Order of results
     * @return BrowsingServiceBundle
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    private ResponseSpec getMyServicesRequestCreation(@javax.annotation.Nullable String keyword, @javax.annotation.Nullable String from, @javax.annotation.Nullable String quantity, @javax.annotation.Nullable String sort, @javax.annotation.Nullable String order) throws WebClientResponseException {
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
     * @param keyword Keyword to refine the search
     * @param from Starting index in the result set
     * @param quantity Quantity to be fetched
     * @param sort Field to use for sorting
     * @param order Order of results
     * @return BrowsingServiceBundle
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<BrowsingServiceBundle> getMyServices(@javax.annotation.Nullable String keyword, @javax.annotation.Nullable String from, @javax.annotation.Nullable String quantity, @javax.annotation.Nullable String sort, @javax.annotation.Nullable String order) throws WebClientResponseException {
        ParameterizedTypeReference<BrowsingServiceBundle> localVarReturnType = new ParameterizedTypeReference<BrowsingServiceBundle>() {};
        return getMyServicesRequestCreation(keyword, from, quantity, sort, order).bodyToMono(localVarReturnType);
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
     * @return ResponseEntity&lt;BrowsingServiceBundle&gt;
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<ResponseEntity<BrowsingServiceBundle>> getMyServicesWithHttpInfo(@javax.annotation.Nullable String keyword, @javax.annotation.Nullable String from, @javax.annotation.Nullable String quantity, @javax.annotation.Nullable String sort, @javax.annotation.Nullable String order) throws WebClientResponseException {
        ParameterizedTypeReference<BrowsingServiceBundle> localVarReturnType = new ParameterizedTypeReference<BrowsingServiceBundle>() {};
        return getMyServicesRequestCreation(keyword, from, quantity, sort, order).toEntity(localVarReturnType);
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
     * @return ResponseSpec
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public ResponseSpec getMyServicesWithResponseSpec(@javax.annotation.Nullable String keyword, @javax.annotation.Nullable String from, @javax.annotation.Nullable String quantity, @javax.annotation.Nullable String sort, @javax.annotation.Nullable String order) throws WebClientResponseException {
        return getMyServicesRequestCreation(keyword, from, quantity, sort, order);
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
}
